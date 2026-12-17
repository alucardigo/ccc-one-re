using CCC.Touch.DomainObjects.Motor;

namespace CCC.Touch.DomainObjects.Engine;

public interface IMotorDbPaintData : IStdDBLine
{
	int MotorPaintHours { get; set; }

	int PaintOverlapNumber { get; set; }

	int PanelType { get; set; }

	MotorPanelType MotorPanelType { get; }

	bool IsPaintUserIncluded { get; }

	bool IsPaintOverhaulIncluded { get; }

	bool IsPaintOtherLineIncluded { get; }

	int EdgeTime { get; set; }

	int LockPillarTime { get; set; }

	int UndersideCompleteTime { get; set; }

	int UndersidePerimeterTime { get; set; }

	int InsideTime { get; set; }

	int OverhaulPaintCode { get; set; }

	int OverhaulPaintSubID { get; set; }

	int PaintOverhaul { get; set; }

	bool IsStoneGuardRequired { get; set; }

	bool IsPaintRequired { get; }

	bool IsClearCoatDisable { get; }

	bool IsEdgeTimeIncluded { get; set; }

	bool IsLockPillarIncluded { get; set; }

	bool IsCompleteTimeIncluded { get; set; }

	bool IsPerimeterTimeIncluded { get; set; }

	bool IsInsideTimeIncluded { get; set; }

	bool IsPaintStageClearCoat { get; set; }

	bool IsPaintStageTwoTone { get; set; }

	bool IsPaintStageThreeStage { get; set; }

	bool IsPaintStageStoneGuard { get; set; }

	bool IsPaintStageEdging { get; set; }

	bool IsPaintStageLockPillar { get; set; }

	bool IsPaintStageUnderside { get; set; }

	bool IsPaintStageUndersidePerimeter { get; set; }

	bool IsPaintStageInside { get; set; }

	bool IsPaintStageRefinishOnCar { get; set; }

	bool IsEdgingAddClearCoat { get; set; }

	bool IsLockPillarAddClearCoat { get; set; }

	bool IsUndersideAddClearCoat { get; set; }

	bool CanModifyPSClearCoat { get; set; }

	bool CanModifyPSTwoTone { get; set; }

	bool CanModifyPSThreeStage { get; set; }

	bool CanModifyPSStoneGuard { get; set; }

	bool CanModifyPSEdging { get; set; }

	bool CanModifyPSLockPillar { get; set; }

	bool CanModifyPSUnderside { get; set; }

	bool CanModifyPSUndersidePerimeter { get; set; }

	bool CanModifyPSInside { get; set; }

	bool CanModifyPSRefinishOnCar { get; set; }

	int FlatPanelHours { get; set; }
}
