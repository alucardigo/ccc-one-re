using CCC.Touch.DomainObjects.Labor;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public class WorkfileLabor : WorkfileItemBase
{
	public LaborType LaborType { get; set; }

	public bool IsIncluded { get; set; }

	public decimal LineUnits { get; set; }

	public decimal ListUnitRateAmount { get; set; }

	public decimal SaleUnitRateAmount { get; set; }

	public string LinePartNumber { get; set; }

	public short LinePartQuantity { get; set; }

	public decimal? LineUnitsAdjustment { get; set; }

	public WorkfileLabor()
		: base(WorkfileItemType.Labor)
	{
	}
}
