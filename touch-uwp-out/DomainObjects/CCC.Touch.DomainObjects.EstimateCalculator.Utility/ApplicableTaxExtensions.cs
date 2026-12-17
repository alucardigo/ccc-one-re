using System.Collections.Generic;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.EstimateCalculator.Utility;

public static class ApplicableTaxExtensions
{
	public class TaxTypeComparer : IComparer<TaxType>
	{
		private readonly Dictionary<TaxType, int> _order = new Dictionary<TaxType, int>();

		public TaxTypeComparer()
		{
			_order.Add(TaxType.Sales, 0);
			_order.Add(TaxType.TotalLoss, 1);
			_order.Add(TaxType.Municipal, 2);
			_order.Add(TaxType.County, 3);
			_order.Add(TaxType.Other1, 4);
			_order.Add(TaxType.Other2, 5);
		}

		public int Compare(TaxType x, TaxType y)
		{
			if (_order[x] == _order[y])
			{
				return 0;
			}
			if (_order[x] <= _order[y])
			{
				return -1;
			}
			return 1;
		}
	}

	public static IEnumerable<TaxType> ToTaxTypeList(this ApplicableTax applicableTax)
	{
		List<TaxType> list = new List<TaxType>();
		if (applicableTax.Sales)
		{
			list.Add(TaxType.Sales);
		}
		if (applicableTax.County)
		{
			list.Add(TaxType.County);
		}
		if (applicableTax.Municipal)
		{
			list.Add(TaxType.Municipal);
		}
		if (applicableTax.TotalLoss)
		{
			list.Add(TaxType.TotalLoss);
		}
		if (applicableTax.Other1)
		{
			list.Add(TaxType.Other1);
		}
		if (applicableTax.Other2)
		{
			list.Add(TaxType.Other2);
		}
		list.Sort(new TaxTypeComparer());
		return list;
	}
}
