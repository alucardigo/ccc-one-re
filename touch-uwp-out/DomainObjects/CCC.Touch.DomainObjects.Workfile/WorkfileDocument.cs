using System;
using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Core.DomainObjects;
using CCC.Touch.DomainObjects.Attachments;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.EventLog;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Lobby;
using CCC.Touch.DomainObjects.ProdSchedule;
using CCC.Touch.DomainObjects.Quote;
using CCC.Touch.DomainObjects.RepairPlan;
using CCC.Touch.DomainObjects.Worker;
using CCC.Touch.DomainObjects.WorkerTask;
using CCC.Touch.DomainObjects.Workfile.Items;
using CCC.Touch.DomainObjects.Workfile.WorkerTask;

namespace CCC.Touch.DomainObjects.Workfile;

[DataContract(Name = "wd")]
public class WorkfileDocument
{
	private decimal? _customerChargeTotalAmount;

	private decimal? _customerPayAmount;

	private decimal? _insurancePayAmount;

	[IgnoreDataMember]
	public List<VendorQuote> Quotes { get; set; }

	[DataMember(Name = "oid")]
	public Guid OfflineTrackingID { get; set; }

	[DataMember(Name = "md")]
	public DateTime? CreatedDateTimeUtc { get; set; }

	[DataMember(Name = "cx")]
	public byte[] CompressedPathwaysXml { get; set; }

	[DataMember(Name = "x")]
	public string Xml { get; set; }

	[DataMember(Name = "id")]
	public long? Id { get; set; }

	[DataMember(Name = "cv")]
	public long? CustomerVisitId { get; set; }

	[DataMember(Name = "rf")]
	public int? RepairFacilityId { get; set; }

	[DataMember(Name = "g")]
	public WorkfileStage Stage { get; set; }

	[DataMember(Name = "s")]
	public WorkfileStatus Status { get; set; }

	[DataMember(Name = "irs")]
	public WorkfileInsuranceReviewStatus? InsuranceReviewStatus { get; set; }

	[DataMember(Name = "ro")]
	public string RepairOrderNumber { get; set; }

	[DataMember(Name = "hn")]
	public string HatNumber { get; set; }

	[DataMember(Name = "crs")]
	public WorkfileCentralReviewStatus? CentralReviewStatus { get; set; }

	[DataMember(Name = "a")]
	public List<WorkfileAttachment> Attachments { get; set; }

	[DataMember(Name = "ar")]
	public List<WorkfileAttachment> AttachmentsRemoved { get; set; }

	[DataMember(Name = "t")]
	public List<WorkerTaskData> WorkerTasks { get; set; }

	[DataMember(Name = "h")]
	public List<HistoryEvent> History { get; set; }

	[DataMember(Name = "l")]
	public LocationData LocationData { get; set; }

	[DataMember(Name = "ls")]
	public FullUserLockStamp LockStamp { get; set; }

	[DataMember(Name = "ver")]
	public Guid VerReportIdentifier { get; set; }

	[DataMember(Name = "ii")]
	public InsuranceInformation InsuranceInformation { get; set; }

	[DataMember(Name = "vi")]
	public VehicleInformation VehicleInformation { get; set; }

	[DataMember(Name = "m")]
	public MarketingInformation MarketingInformation { get; set; }

	[DataMember(Name = "r")]
	public RentalInformation RentalInformation { get; set; }

	[DataMember(Name = "sw")]
	public WorkerSimple ServiceWriter { get; set; }

	[DataMember(Name = "cpi")]
	public int? CallPlanID { get; set; }

	[DataMember(Name = "con")]
	public List<Contact> Contacts { get; set; }

	[DataMember(Name = "vmi")]
	public short? VinDecodeMessageID { get; set; }

	[DataMember(Name = "vdfv")]
	public bool IsVehicleDecodedFromVin { get; set; }

	[DataMember(Name = "af")]
	public AssignmentMappingDocument AssignmentMappingDocument { get; set; }

	[DataMember(Name = "dm")]
	public DispatchMappingDocument DispatchMappingDocument { get; set; }

	[DataMember(Name = "rp")]
	public List<CustomerVisitRepairPhase> RepairPhases { get; set; }

	[DataMember(Name = "wo")]
	public WorkfileOrigin WorkfileOrigin { get; set; }

	[DataMember(Name = "ct")]
	public byte ClaimTypeID { get; set; }

	[DataMember(Name = "altc")]
	public string AssignmentLossTypeCode { get; set; }

	[DataMember(Name = "insc")]
	public List<InsuranceContactData> InsuranceContacts { get; set; }

	[DataMember(Name = "wfn")]
	public List<WorkfileNote> WorkfileNotes { get; set; }

	[DataMember(Name = "esvc")]
	public string EstimateSourceVendorCode { get; set; }

	[DataMember(Name = "itl")]
	public bool IsTotalLoss { get; set; }

	[DataMember(Name = "atl")]
	public bool? IsTotalLossOnAssignment { get; set; }

	[DataMember(Name = "wfpi")]
	public WorkfilePartItems PartItems { get; set; }

	[DataMember(Name = "wfli")]
	public WorkfileLaborItems LaborItems { get; set; }

	[DataMember(Name = "wfsi")]
	public WorkfileSubletItems SubletItems { get; set; }

	[DataMember(Name = "wfmi")]
	public WorkfileMaterialItems MaterialItems { get; set; }

	[DataMember(Name = "wfci")]
	public WorkfileChargeItems ChargeItems { get; set; }

	[DataMember(Name = "wfii")]
	public WorkfileInformationItems InformationItems { get; set; }

	[DataMember(Name = "rpc")]
	public string RepairPlanComments { get; set; }

	[DataMember(Name = "wfcr")]
	public WorkfileCancelReason CancelReason { get; set; }

	[DataMember(Name = "lc")]
	public int LinkedCount { get; set; }

	[DataMember(Name = "dml")]
	public List<DealerManagementRepairOrderLink> DealerManagementRepairOrderLinks { get; set; }

	[DataMember(Name = "wfd")]
	public WorkfileDocuments Documents { get; set; }

	[DataMember(Name = "ms")]
	public List<WorkfileMaterialSummary> MaterialSummaries { get; set; }

	[DataMember(Name = "lw")]
	public List<WorkfileLinkDetail> LinkedWorkfiles { get; set; }

	public bool IsLinked => LinkedCount > 0;

	public bool IsClosed
	{
		get
		{
			if (Status != WorkfileStatus.AutoClosed)
			{
				return Status == WorkfileStatus.Closed;
			}
			return true;
		}
	}

	public bool IsCancelled
	{
		get
		{
			if (IsClosed)
			{
				return CancelReason != null;
			}
			return false;
		}
	}

	public bool RepairPlanExists
	{
		get
		{
			WorkerTaskData vehicleInWorkerTask = WorkerTasks.GetVehicleInWorkerTask();
			WorkerTaskData repairStartedWorkerTask = WorkerTasks.GetRepairStartedWorkerTask();
			WorkerTaskData repairCompletedWorkerTask = WorkerTasks.GetRepairCompletedWorkerTask();
			WorkerTaskData vehicleOutWorkerTask = WorkerTasks.GetVehicleOutWorkerTask();
			if ((vehicleInWorkerTask != null && vehicleInWorkerTask.FinalDueDateTime.HasValue) || (repairStartedWorkerTask != null && repairStartedWorkerTask.FinalDueDateTime.HasValue) || (repairCompletedWorkerTask != null && repairCompletedWorkerTask.FinalDueDateTime.HasValue) || (vehicleOutWorkerTask != null && vehicleOutWorkerTask.FinalDueDateTime.HasValue) || RepairPhases.Count > 0)
			{
				return true;
			}
			return false;
		}
	}

	[IgnoreDataMember]
	public string ChangeReasonNotes { get; set; }

	[IgnoreDataMember]
	public RepairsCompletedChangeReasonType? ChangeReason { get; set; }

	[DataMember(Name = "le")]
	public bool LinesExist { get; set; }

	[DataMember(Name = "cev")]
	public string CurrentEstimateVersion { get; set; }

	[DataMember(Name = "iel")]
	public bool? IsEstimateLocked { get; set; }

	[IgnoreDataMember]
	public decimal CustomerChargeTotalAmount
	{
		get
		{
			if (!_customerChargeTotalAmount.HasValue)
			{
				decimal d = 0m;
				foreach (WorkfileCharge chargeItem in ChargeItems)
				{
					if (chargeItem.ChargeType != ChargeType.OTBE || InsuranceInformation.ReplacementCostOption != true)
					{
						d += chargeItem.SaleAmount;
					}
				}
				_customerChargeTotalAmount = Math.Round(d, 2, MidpointRounding.AwayFromZero);
			}
			return _customerChargeTotalAmount ?? 0m;
		}
	}

	[IgnoreDataMember]
	public decimal CustomerPayAmount
	{
		get
		{
			if (!_customerPayAmount.HasValue)
			{
				decimal value;
				if (InsuranceInformation.IsInsurancePay)
				{
					if (InsuranceInformation.DeductibleType != InsuranceDeductibleType.Percent)
					{
						value = Math.Min(InsuranceInformation.DeductibleAmountAfterCredit + InsuranceInformation.InsurerPrepaidAmount.GetValueOrDefault() + CustomerChargeTotalAmount, EstimateGrossTotalAmount.GetValueOrDefault());
					}
					else
					{
						value = ((!InsuranceInformation.DeductiblePercent.HasValue) ? 0m : Math.Min(InsuranceInformation.DeductiblePercent.Value * EstimateGrossTotalAmount.GetValueOrDefault() - InsuranceInformation.DeductibleCreditAmount.GetValueOrDefault() + InsuranceInformation.InsurerPrepaidAmount.GetValueOrDefault() + CustomerChargeTotalAmount, EstimateGrossTotalAmount.GetValueOrDefault()));
					}
				}
				else
				{
					value = ((!InsuranceInformation.IsInternalOrWarranty) ? EstimateGrossTotalAmount.GetValueOrDefault() : 0m);
				}
				_customerPayAmount = value;
			}
			return _customerPayAmount ?? 0m;
		}
	}

	[IgnoreDataMember]
	public decimal InsurancePayAmount
	{
		get
		{
			if (!_insurancePayAmount.HasValue)
			{
				decimal num = (InsuranceInformation.IsInsurancePay ? EstimateGrossTotalAmount.GetValueOrDefault() : 0m);
				num = Math.Max(0m, num - CustomerPayAmount);
				_insurancePayAmount = num;
			}
			return _insurancePayAmount ?? 0m;
		}
	}

	[DataMember(Name = "egta")]
	public decimal? EstimateGrossTotalAmount { get; set; }

	[DataMember(Name = "eipa")]
	public decimal? EstimateInsurancePayAmount { get; set; }

	[DataMember(Name = "eid")]
	public long? CurrentEstimateId { get; set; }

	[IgnoreDataMember]
	public bool IsLobbyFormMerged { get; set; }

	[IgnoreDataMember]
	public LobbyFormData LobbyForm { get; set; }

	[IgnoreDataMember]
	public LobbyRepairerSettings LobbyRepairerSettings { get; set; }

	[DataMember(Name = "cc")]
	public int? CheckoutCount { get; set; }

	[DataMember(Name = "sop")]
	public WorkfileSopData SopData { get; set; }

	[IgnoreDataMember]
	public WorkHoursCalendar Calendar { get; set; }

	[IgnoreDataMember]
	public WorkHoursCalendar CustomerServiceCalendar { get; set; }

	public WorkfileDocument()
	{
		OfflineTrackingID = Guid.NewGuid();
		Attachments = new List<WorkfileAttachment>();
		AttachmentsRemoved = new List<WorkfileAttachment>();
		WorkerTasks = new List<WorkerTaskData>();
		History = new List<HistoryEvent>();
		Contacts = new List<Contact>();
		RepairPhases = new List<CustomerVisitRepairPhase>();
		InsuranceContacts = new List<InsuranceContactData>();
		WorkfileNotes = new List<WorkfileNote>();
		PartItems = new WorkfilePartItems();
		LaborItems = new WorkfileLaborItems();
		SubletItems = new WorkfileSubletItems();
		MaterialItems = new WorkfileMaterialItems();
		ChargeItems = new WorkfileChargeItems();
		InformationItems = new WorkfileInformationItems();
		Documents = new WorkfileDocuments();
		MaterialSummaries = new List<WorkfileMaterialSummary>();
		LinkedWorkfiles = new List<WorkfileLinkDetail>();
		Quotes = new List<VendorQuote>();
		DealerManagementRepairOrderLinks = new List<DealerManagementRepairOrderLink>();
	}

	public WorkfileDocument(long workfileId)
		: this()
	{
		Id = workfileId;
	}
}
