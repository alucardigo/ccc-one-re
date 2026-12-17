using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public class WorkfileSublet : WorkfileItemBase
{
	public AdditionalCostType AdditionalCostType { get; set; }

	public WorkfileSublet()
		: base(WorkfileItemType.Sublet)
	{
	}
}
