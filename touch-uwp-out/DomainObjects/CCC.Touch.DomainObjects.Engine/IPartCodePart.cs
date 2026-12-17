using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.Engine;

public interface IPartCodePart
{
	string PartCode { get; set; }

	string Description { get; set; }

	EstimatePartType PartType { get; set; }

	EstimateOperationType OperationType { get; set; }

	decimal Price { get; set; }

	decimal PaintHours { get; set; }

	decimal LaborHours { get; set; }

	ChargeCategorySubType LaborChargeCategory { get; set; }

	ChargeCategorySubType PartChargeCategory { get; set; }

	string LinkingPartCode { get; set; }

	string CCCPartType { get; set; }

	string ClaimTypes { get; set; }

	string GroupId { get; set; }
}
