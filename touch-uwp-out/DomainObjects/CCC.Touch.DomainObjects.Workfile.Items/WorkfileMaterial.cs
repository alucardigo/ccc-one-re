using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public class WorkfileMaterial : WorkfileItemBase
{
	public MaterialType MaterialType { get; set; }

	public decimal ListUnitRateAmount { get; set; }

	public decimal SaleUnitRateAmount { get; set; }

	public decimal LineUnits { get; set; }

	public WorkfileMaterial()
		: base(WorkfileItemType.Material)
	{
	}
}
