using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.Engine;

public sealed class PartCodePart : IStdDBPart
{
	public string PartCode { get; set; }

	public string CCCPartType { get; set; }

	public string ClaimTypes { get; set; }

	public string Description { get; set; }

	public string GroupId { get; set; }

	public decimal LaborHours { get; set; }

	public string LinkingPartCode { get; set; }

	public EstimateOperationType OperationType { get; set; }

	public decimal PaintHours { get; set; }

	public ChargeCategorySubType PartChargeCategory { get; set; }

	public ChargeCategorySubType LaborChargeCategory { get; set; }

	public EstimatePartType PartType { get; set; }

	public decimal Price { get; set; }
}
