namespace CCC.Touch.DomainObjects.Estimating.Towing;

public sealed class TowingWorksheet
{
	public TowItemCollection TowItems { get; set; }

	public string Notes { get; set; }

	public TowingTotals Totals { get; set; }

	public TowingWorksheet()
	{
		TowItems = new TowItemCollection();
		Totals = new TowingTotals();
	}
}
