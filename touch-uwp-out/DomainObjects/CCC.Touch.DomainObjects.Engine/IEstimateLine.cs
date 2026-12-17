using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.Engine;

public interface IEstimateLine
{
	string Description { get; set; }

	int LineNumber { get; set; }

	int EntryNumber { get; set; }

	GenericLineSourceType GenericLineSource { get; set; }

	GenericLineSourceSubType GenericLineSourceSubType { get; set; }

	ChargeCategorySubType LaborChargeCategorySubType { get; }

	int GroupNumber { get; set; }

	byte LaborCategory { get; set; }

	int LaborHours { get; set; }

	int LineBlockID { get; set; }

	EstimateOperationType LineOperation { get; set; }

	bool ManualLaborIncluded { get; set; }

	bool ManualPriceIncluded { get; set; }

	bool ManualPaintIncluded { get; set; }

	string OemPartNumber { get; set; }

	bool IsOpenItem { get; set; }

	short OriginalEstID { get; set; }

	int OriginalLaborHours { get; set; }

	int OriginalPaintHours { get; set; }

	int OriginalPartPrice { get; set; }

	int PaintHours { get; set; }

	int PartPrice { get; set; }

	int PartQuantity { get; set; }

	EstimatePartType PartType { get; set; }

	int UnitLaborHours { get; set; }

	int UnitPaintHours { get; set; }

	bool IsLaborIncluded { get; }

	bool IsPriceIncluded { get; }

	bool IsPaintIncluded { get; }

	bool? IsGlassPart { get; }

	bool IsLaborDifferent { get; }

	bool IsPriceDifferent { get; }

	bool IsPaintDifferent { get; }

	EstimateLineTotal Total { get; }

	EstimateLineData LineData { get; }

	IMotorDbData MotorData { get; }

	IMotorDbPaintData MotorPaintData { get; }

	IEstimateLine Clone();

	bool SetIDBData(IStdDBLine dbData);

	T GetIDBData<T>() where T : IStdDBLine;

	IStdDBLine[] GetIDBDataList();

	void RemoveIDBData(object dbData);
}
