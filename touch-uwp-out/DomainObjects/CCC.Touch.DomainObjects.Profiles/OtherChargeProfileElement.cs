using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class OtherChargeProfileElement
{
	public int Id { get; set; }

	public string Description { get; set; }

	public int Quantity { get; set; }

	public decimal UnitPrice { get; set; }

	public short ModifiedByEstimateId { get; set; }

	public ChargeCategorySubType ChargeCategory { get; set; }
}
