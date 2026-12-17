using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Reports;

public enum ReportNames
{
	[Report(DocumentType.Estimate)]
	[Display(Name = "Unrelated Prior Damage")]
	UnrelatedPriorDamage,
	[Report(DocumentType.Estimate)]
	[Display(Name = "Related Prior Damage")]
	RelatedPriorDamage,
	[Report(DocumentType.Estimate)]
	[Display(Name = "Prior Damage")]
	PriorDamage,
	[Report(DocumentType.Estimate)]
	Estimate,
	[Display(Name = "Current Estimate")]
	[Report(DocumentType.Estimate)]
	CurrentEstimate,
	[Report(DocumentType.Estimate)]
	Supplement,
	[Report(DocumentType.Estimate)]
	[Display(Name = "Parts List")]
	PartsList,
	[Report(DocumentType.Other)]
	[Display(Name = "Recall Notices")]
	RecallNotices,
	[Report(DocumentType.Other)]
	[Display(Name = "Vehicle Recall Notice")]
	VehicleRecallNotice,
	[Report(DocumentType.Other)]
	[Display(Name = "Alternate Parts Usage")]
	AlternatePartsUsage,
	[Report(DocumentType.Other)]
	[Display(Name = "Paintless Dent Repair Worksheet")]
	PdrWorksheet,
	[Report(DocumentType.Estimate)]
	[Display(Name = "Framesheet Report")]
	FrameSheet,
	[Report(DocumentType.Estimate)]
	[Display(Name = "Towing Worksheet")]
	TowWorkSheet,
	[Report(DocumentType.Other)]
	[Display(Name = "Work Order")]
	WorkOrder,
	[Report(DocumentType.Other)]
	[Display(Name = "Self Audit")]
	SelfAudit,
	[Display(Name = "Purchase Order")]
	PurchaseOrder,
	[Report(DocumentType.Other)]
	[Display(Name = "Advisor Report")]
	AdvisorReport,
	[Report(DocumentType.Other)]
	[Display(Name = "VIS Report")]
	VisReport,
	[Display(Name = "Image Report")]
	ImageReport,
	[Report(DocumentType.Estimate)]
	[Display(Name = "Assignment Sheet")]
	AssignmentSheet,
	[Report(DocumentType.Other)]
	[Display(Name = "Estimate to Repair")]
	RepairOrderEstimateReport,
	[Report(DocumentType.Other)]
	[Display(Name = "Work Orders - By Labor Assignment")]
	WorkOrdersReport,
	[Report(DocumentType.Other)]
	[Display(Name = "Work Orders - By Technician")]
	WorkOrdersByTechnicianReport,
	[Report(DocumentType.Other)]
	[Display(Name = "Parts Reconciliation")]
	PartsReconciliationReport,
	[Report(DocumentType.Other)]
	[Display(Name = "Final Bill")]
	RepairOrderFinalBillReport,
	[Report(DocumentType.Other)]
	[Display(Name = "Windshield Tag")]
	WindshieldTagReport,
	[Report(DocumentType.Other)]
	[Display(Name = "Windshield Tag")]
	QrWindshieldTagReport,
	[Report(DocumentType.Other)]
	[Display(Name = "Windshield Tag - Small")]
	SmallQrWindshieldTagReport,
	[Report(DocumentType.Other)]
	[Display(Name = "Workfile Cover Sheet")]
	WorkfileCoverSheetReport,
	[Report(DocumentType.Other)]
	[Display(Name = "Signed Document")]
	SignedDocument
}
