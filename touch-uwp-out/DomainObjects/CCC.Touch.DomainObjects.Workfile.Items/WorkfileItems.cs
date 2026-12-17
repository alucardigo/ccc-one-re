using System.Collections.Generic;
using System.Linq;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public class WorkfileItems : List<WorkfileItemBase>
{
	private List<WorkfileInformation> _orderedInformationItems = new List<WorkfileInformation>();

	public WorkfilePartItems PartItems { get; set; }

	public WorkfileLaborItems LaborItems { get; set; }

	public WorkfileSubletItems SubletItems { get; set; }

	public WorkfileMaterialItems MaterialItems { get; set; }

	public WorkfileChargeItems ChargeItems { get; set; }

	public WorkfileInformationItems InformationItems { get; set; }

	public WorkfileItems()
	{
		PartItems = new WorkfilePartItems();
		LaborItems = new WorkfileLaborItems();
		SubletItems = new WorkfileSubletItems();
		MaterialItems = new WorkfileMaterialItems();
		ChargeItems = new WorkfileChargeItems();
		InformationItems = new WorkfileInformationItems();
	}

	public new void Add(WorkfileItemBase workfileItem)
	{
		Guard.RequireIsNotNull(workfileItem, "WorkfileItem");
		addSortedItem(workfileItem);
		base.Add(workfileItem);
	}

	public new void AddRange(IEnumerable<WorkfileItemBase> workfileItems)
	{
		Guard.RequireIsNotNull(workfileItems, "WorkfileItems");
		foreach (WorkfileItemBase workfileItem in workfileItems)
		{
			Add(workfileItem);
		}
	}

	public new void Clear()
	{
		base.Clear();
		PartItems.Clear();
		LaborItems.Clear();
		SubletItems.Clear();
		MaterialItems.Clear();
		ChargeItems.Clear();
		InformationItems.Clear();
	}

	public WorkfileInformation GetItemGroup(WorkfileItemBase workfileItem)
	{
		return _orderedInformationItems.FirstOrDefault((WorkfileInformation i) => i.LineNumber < workfileItem.LineNumber);
	}

	private void addSortedItem(WorkfileItemBase repairOrderItem)
	{
		switch (repairOrderItem.WorkfileItemType)
		{
		case WorkfileItemType.Part:
			PartItems.Add(repairOrderItem as WorkfilePart);
			break;
		case WorkfileItemType.Labor:
			LaborItems.Add(repairOrderItem as WorkfileLabor);
			break;
		case WorkfileItemType.Sublet:
			SubletItems.Add(repairOrderItem as WorkfileSublet);
			break;
		case WorkfileItemType.Material:
			MaterialItems.Add(repairOrderItem as WorkfileMaterial);
			break;
		case WorkfileItemType.Charge:
			ChargeItems.Add(repairOrderItem as WorkfileCharge);
			break;
		case WorkfileItemType.Information:
			InformationItems.Add(repairOrderItem as WorkfileInformation);
			_orderedInformationItems = InformationItems.OrderByDescending((WorkfileInformation i) => i.LineNumber).ToList();
			break;
		default:
			throw new CCCEnumSwitchException(repairOrderItem.WorkfileItemType);
		}
	}
}
