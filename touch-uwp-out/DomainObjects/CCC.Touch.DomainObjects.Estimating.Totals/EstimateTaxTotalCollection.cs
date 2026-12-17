using System.Collections.Generic;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.Estimating.Totals;

public class EstimateTaxTotalCollection : List<EstimateTaxTotal>
{
	public static EstimateTaxTotalCollection operator -(EstimateTaxTotalCollection collection1, EstimateTaxTotalCollection collection2)
	{
		EstimateTaxTotalCollection estimateTaxTotalCollection = new EstimateTaxTotalCollection();
		Dictionary<TaxType, EstimateTaxTotal> dictionary = new Dictionary<TaxType, EstimateTaxTotal>();
		foreach (EstimateTaxTotal item in collection1)
		{
			dictionary.Add(item.TaxType, item);
		}
		foreach (EstimateTaxTotal item2 in collection2)
		{
			EstimateTaxTotal estimateTaxTotal = null;
			if (dictionary.ContainsKey(item2.TaxType))
			{
				estimateTaxTotal = dictionary[item2.TaxType];
				dictionary.Remove(item2.TaxType);
			}
			else
			{
				estimateTaxTotal = new EstimateTaxTotal
				{
					TaxType = item2.TaxType,
					EffectiveStage = item2.EffectiveStage
				};
			}
			estimateTaxTotalCollection.Add(estimateTaxTotal - item2);
		}
		foreach (EstimateTaxTotal value in dictionary.Values)
		{
			estimateTaxTotalCollection.Add(new EstimateTaxTotal
			{
				TaxType = value.TaxType,
				Amount = value.Amount,
				TaxableAmount = value.TaxableAmount,
				EffectiveStage = value.EffectiveStage
			});
		}
		return estimateTaxTotalCollection;
	}

	public EstimateTaxTotal FindByType(TaxType taxType)
	{
		using (Enumerator enumerator = GetEnumerator())
		{
			while (enumerator.MoveNext())
			{
				EstimateTaxTotal current = enumerator.Current;
				if (current != null && current.TaxType == taxType)
				{
					return current;
				}
			}
		}
		return null;
	}
}
