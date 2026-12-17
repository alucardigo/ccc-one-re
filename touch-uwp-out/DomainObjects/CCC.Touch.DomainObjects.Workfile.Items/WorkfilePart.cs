using System;
using CCC.Touch.DomainObjects.Parts;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public class WorkfilePart : WorkfileItemBase
{
	public PartType PartType { get; set; }

	public PartStatus PartStatus { get; set; }

	public bool IsAlternate { get; set; }

	public string PartNumber { get; set; }

	public string AltPartNumber { get; set; }

	public decimal ListUnitAmount { get; set; }

	public decimal SaleUnitAmount { get; set; }

	public short LineQuantity { get; set; }

	public BackorderStatus BackorderStatus { get; set; }

	public DateTime? BackorderExpectedDate { get; set; }

	public DateTime? BackorderReceivedDate { get; set; }

	public string BackorderNotes { get; set; }

	public bool AllowOrdering { get; set; }

	public WorkfilePart()
		: base(WorkfileItemType.Part)
	{
	}
}
