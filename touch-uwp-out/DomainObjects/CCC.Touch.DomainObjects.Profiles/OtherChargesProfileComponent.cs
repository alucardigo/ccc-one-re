using System.Linq;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class OtherChargesProfileComponent : IDefaultingProfileComponent<OtherChargesProfileComponent>
{
	public OtherChargesProfileElementCollection OtherCharges { get; set; }

	public OtherChargesProfileComponent()
	{
		OtherCharges = new OtherChargesProfileElementCollection();
	}

	public OtherChargesProfileComponent SetDefaults()
	{
		if (OtherCharges.Count == 0)
		{
			if (OtherCharges.FirstOrDefault((OtherChargeProfileElement x) => x.ChargeCategory == ChargeCategorySubType.MiscEpc && x.Description == ChargeCategorySubType.MiscEpc.GetDisplayName()) == null)
			{
				OtherCharges.Add(new OtherChargeProfileElement
				{
					Id = 0,
					Description = ChargeCategorySubType.MiscEpc.GetDisplayName(),
					ChargeCategory = ChargeCategorySubType.MiscEpc,
					Quantity = 0,
					UnitPrice = 0m,
					ModifiedByEstimateId = 0
				});
			}
			if (OtherCharges.FirstOrDefault((OtherChargeProfileElement x) => x.ChargeCategory == ChargeCategorySubType.MiscStorage && x.Description == ChargeCategorySubType.MiscStorage.GetDisplayName()) == null)
			{
				OtherCharges.Add(new OtherChargeProfileElement
				{
					Id = 0,
					Description = ChargeCategorySubType.MiscStorage.GetDisplayName(),
					ChargeCategory = ChargeCategorySubType.MiscStorage,
					Quantity = 0,
					UnitPrice = 0m,
					ModifiedByEstimateId = 0
				});
			}
			if (OtherCharges.FirstOrDefault((OtherChargeProfileElement x) => x.ChargeCategory == ChargeCategorySubType.MiscTowing && x.Description == ChargeCategorySubType.MiscTowing.GetDisplayName()) == null)
			{
				OtherCharges.Add(new OtherChargeProfileElement
				{
					Id = 0,
					Description = ChargeCategorySubType.MiscTowing.GetDisplayName(),
					ChargeCategory = ChargeCategorySubType.MiscTowing,
					Quantity = 0,
					UnitPrice = 0m,
					ModifiedByEstimateId = 0
				});
			}
		}
		return this;
	}
}
