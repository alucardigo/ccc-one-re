using System;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.Estimating;

public sealed class EstimateOtherCharge : IComparable
{
	public int Id { get; set; }

	public string Description { get; set; }

	public int Quantity { get; set; }

	public decimal UnitPrice { get; set; }

	public decimal Amount => UnitPrice * (decimal)Quantity;

	public ChargeCategorySubType ChargeType { get; set; }

	public int ModifiedByEstimateId { get; set; }

	public EstimateOtherCharge()
	{
		ChargeType = ChargeCategorySubType.NoChrg;
	}

	public EstimateOtherCharge Clone()
	{
		return (EstimateOtherCharge)MemberwiseClone();
	}

	public int CompareTo(object obj)
	{
		if (!(obj is EstimateOtherCharge))
		{
			return 1;
		}
		int num = ModifiedByEstimateId.CompareTo(((EstimateOtherCharge)obj).ModifiedByEstimateId);
		if (num != 0)
		{
			return num;
		}
		return Id.CompareTo(((EstimateOtherCharge)obj).Id);
	}
}
