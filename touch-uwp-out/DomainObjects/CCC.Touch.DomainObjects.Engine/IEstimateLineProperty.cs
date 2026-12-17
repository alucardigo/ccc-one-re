using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Patterns;

namespace CCC.Touch.DomainObjects.Engine;

public interface IEstimateLineProperty : ICloneable<IEstimateLineProperty>
{
	bool CanModifyDescription { get; }

	bool CanModifyGenericLineSourceSubType { get; }

	bool CanModifyPartPrice { get; }

	bool CanModifyLaborHours { get; }

	bool CanModifyPaintHours { get; }

	bool CanModifyLaborCategory { get; }

	bool CanModifyManualPriceIncluded { get; }

	bool CanModifyManualLaborIncluded { get; }

	bool CanModifyManualPaintIncluded { get; }

	bool CanModifyLineOperation { get; }

	bool CanModifyIsOpenItem { get; }

	bool CanModifyPartType { get; }

	bool CanModifyPartQuantity { get; }

	bool CanModifyOemPartNumber { get; }

	bool CanModifyRestoreOrgValue { get; }

	string Description { get; set; }

	GenericLineSourceType GenericLineSource { get; }

	GenericLineSourceSubType GenericLineSourceSubType { get; set; }

	byte LaborCategory { get; set; }

	int LaborHours { get; set; }

	EstimateOperationType LineOperation { get; set; }

	bool ManualLaborIncluded { get; set; }

	bool ManualPriceIncluded { get; set; }

	bool ManualPaintIncluded { get; set; }

	string OemPartNumber { get; set; }

	bool IsOpenItem { get; set; }

	int OriginalLaborHours { get; set; }

	int OriginalPaintHours { get; set; }

	int OriginalPartPrice { get; set; }

	int PaintHours { get; set; }

	int PartPrice { get; set; }

	int PartQuantity { get; set; }

	EstimatePartType PartType { get; set; }

	int UnitLaborHours { get; set; }

	int UnitPaintHours { get; set; }

	bool RestoreOrgValue { get; set; }

	byte PartClassification { get; set; }

	int? GroupNumber { get; }

	int? OriginalEntryNumber { get; }

	EstimateLineData LineData { get; }

	IMotorDbPropertyData MotorData { get; }

	IMotorDbPaintData MotorPaintData { get; }

	void SetLineToProperty(IEstimateLine estimateLine);

	void SetPropertyToLine(IEstimateLine estimateLine);

	void SetModifyFlagsToFalse();

	void SetModifyDescription(bool modify);

	void SetModifyGenericLineSourceSubType(bool modify);

	void SetModifyPartPrice(bool modify);

	void SetModifyLaborHours(bool modify);

	void SetModifyPaintHours(bool modify);

	void SetModifyLaborCategory(bool modify);

	void SetModifyManualPriceIncluded(bool modify);

	void SetModifyManualLaborIncluded(bool modify);

	void SetModifyManualPaintIncluded(bool modify);

	void SetModifyLineOperation(bool modify);

	void SetModifyIsOpenItem(bool modify);

	void SetModifyPartType(bool modify);

	void SetModifyPartQuantity(bool modify);

	void SetModifyOEMPartNumber(bool modify);

	void SetModifyRestoreOrgValue(bool modify);

	void SetIDBPropData(object dbPropData);

	void RemoveIDBPropData(object dbPropData);

	T GetIDBPropData<T>();
}
