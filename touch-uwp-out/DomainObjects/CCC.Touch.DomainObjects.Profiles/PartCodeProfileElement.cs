using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.LineData;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class PartCodeProfileElement
{
	public string PartCode { get; set; }

	public string Description { get; set; }

	public EstimatePartType PartType { get; set; }

	public EstimateOperationType OperationType { get; set; }

	public decimal Price { get; set; }

	public decimal PaintHours { get; set; }

	public decimal LaborHours { get; set; }

	public ChargeCategorySubType LaborChargeCategory { get; set; }

	public ChargeCategorySubType PartChargeCategory { get; set; }

	public string LinkingPartCode { get; set; }

	public string CCCPartType { get; set; }

	public string ClaimTypes { get; set; }

	public string GroupId { get; set; }

	public static implicit operator PartCodeData(PartCodeProfileElement profileElement)
	{
		return new PartCodeData
		{
			PartCodeId = profileElement.PartCode,
			GroupId = (string.IsNullOrWhiteSpace(profileElement.GroupId) ? ((short?)null) : new short?(short.Parse(profileElement.GroupId))),
			Description = profileElement.Description,
			PartType = profileElement.PartType,
			OperationType = profileElement.OperationType,
			LaborChargeCategory = profileElement.LaborChargeCategory,
			PartChargeCategory = profileElement.PartChargeCategory,
			CCCPartType = profileElement.CCCPartType,
			Price = profileElement.Price,
			LaborHours = profileElement.LaborHours,
			PaintHours = profileElement.PaintHours,
			RFPartCode = profileElement.LinkingPartCode,
			ClaimTypes = profileElement.ClaimTypes
		};
	}

	public static implicit operator PartCodePart(PartCodeProfileElement profileElement)
	{
		return new PartCodePart
		{
			PartCode = profileElement.PartCode,
			Description = profileElement.Description,
			PartType = profileElement.PartType,
			OperationType = profileElement.OperationType,
			Price = profileElement.Price,
			PaintHours = profileElement.PaintHours,
			LaborHours = profileElement.LaborHours,
			LaborChargeCategory = profileElement.LaborChargeCategory,
			PartChargeCategory = profileElement.PartChargeCategory,
			LinkingPartCode = profileElement.LinkingPartCode,
			CCCPartType = profileElement.CCCPartType,
			ClaimTypes = profileElement.ClaimTypes,
			GroupId = profileElement.GroupId
		};
	}

	public PartCodeProfileElement Clone()
	{
		return (PartCodeProfileElement)MemberwiseClone();
	}
}
