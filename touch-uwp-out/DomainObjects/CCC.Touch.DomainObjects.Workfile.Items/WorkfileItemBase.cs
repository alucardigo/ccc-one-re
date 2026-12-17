using System;
using CCC.Touch.DomainObjects.Account;
using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public class WorkfileItemBase
{
	public long? WorkfileItemId { get; set; }

	public long? PriorWorkfileItemId { get; set; }

	public WorkfileItemType WorkfileItemType { get; set; }

	public WorkfileItemStatus WorkfileItemStatus { get; set; }

	public OperationType OperationType { get; set; }

	public long? EstimateItemId { get; set; }

	public DateTime? CreatedDateTime { get; set; }

	public short LineNumber { get; set; }

	public decimal ListAmount { get; set; }

	public decimal SaleAmount { get; set; }

	public decimal SaleAdjustmentPercent { get; set; }

	public bool IsTaxable { get; set; }

	public decimal TaxRatePercent { get; set; }

	public string ItemDescription { get; set; }

	public string EstimateLineIndicator { get; set; }

	public short? EstimateLineNumber { get; set; }

	public int? EstimateLineGroup { get; set; }

	public int? EstimateLineKey { get; set; }

	public int? EstimateUniqueSequenceNumber { get; set; }

	public AccountData Account { get; set; }

	public bool IsAdjustmentItem { get; set; }

	public decimal? OriginalSaleAmount { get; set; }

	public int? WorkfileSaleAdjustmentId { get; set; }

	public decimal SaleAdjustmentAmount => (OriginalSaleAmount ?? SaleAmount) - ListAmount;

	public WorkfileItemBase()
	{
	}

	protected WorkfileItemBase(WorkfileItemType type)
	{
		WorkfileItemType = type;
	}
}
