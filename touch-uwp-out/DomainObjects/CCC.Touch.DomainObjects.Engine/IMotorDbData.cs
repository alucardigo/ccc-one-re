using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects.Engine;

public interface IMotorDbData : IStdDBLine
{
	bool AsteriskForClearCoat { get; }

	bool IsTypeClearCoatCap { get; }

	bool IsTypeClearCoatNoCap { get; }

	bool IsTypeClearCoat { get; }

	bool IsDrillTime { get; }

	EstimateLineSourceType LineSource { get; set; }

	int MotorPartPrice { get; }

	byte LogicFlagPartClassification { get; }

	int GroupID { get; }

	int SubGroupID { get; }

	int? ComponentID { get; }

	int? AttachmentID { get; }

	byte? LocationID { get; }

	byte? PositionID { get; }

	int? PncNumber { get; }

	byte MotorCategory { get; }

	short FootNoteId { get; }

	bool IsLaborEnabled();
}
