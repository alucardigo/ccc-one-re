using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Motor;

namespace CCC.Touch.DomainObjects.Engine;

public interface IMotorDbPropertyData
{
	EstimateLineSourceType? LineSource { get; }

	EstimateAutomatedLineType AutomatedLineType { get; }

	int GroupId { get; }

	int SubGroupId { get; }

	IMotorPartIdentifier PartIdentifier { get; }

	int MotorPartPrice { get; set; }

	int MotorLaborHours { get; set; }

	byte PriceIncludeType { get; set; }

	byte LaborIncludeType { get; set; }

	byte MotorCategory { get; set; }

	int RearBumperRI { get; set; }

	int BackGlassRI { get; set; }

	int? DrillTime { get; set; }

	bool DrillTimeYN { get; set; }

	bool IsNewPanel { get; set; }

	short RearBumperRIIndexNumber { get; set; }

	short BackGlassRIIndexNumber { get; set; }

	string LaborAddIndexes { get; set; }

	bool CanModifyDrillTimeYN { get; set; }

	bool CanModifyLaborHours { get; }
}
