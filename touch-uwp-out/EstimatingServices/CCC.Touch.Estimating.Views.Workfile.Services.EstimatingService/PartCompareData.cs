namespace CCC.Touch.Estimating.Views.Workfile.Services.EstimatingService;

public sealed class PartCompareData
{
	public bool ManualPriceInclude { get; set; }

	public bool ManualLaborInclude { get; set; }

	public bool ManualPaintInclude { get; set; }

	public int PreAdjustmentPrice { get; set; }

	public int Price { get; set; }

	public int LaborHours { get; set; }

	public int PaintHours { get; set; }

	public string Description { get; set; }
}
