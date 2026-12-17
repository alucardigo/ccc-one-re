using System;
using System.Linq;

namespace CCC.Touch.DomainObjects.Events;

public static class WorkfileEventCodes
{
	public const string RepairOrderReOpened = "RSMOP";

	public const string RepairWorkStarted = "RSMST";

	public const string RepairWorkCompleted = "RSMCL";

	public const string RepairWorkCancelled = "RSMXR";

	public const string AssignmentCancelled = "RSMXA";

	public const string CorrespondencePrinted = "FPAA";

	public const string CorrespondenceRePrinted = "FRPT";

	public const string WorkFileCreated = "VWFC";

	public const string WorkFileStateChanged = "WFST";

	public const string WorkFileExternalized = "IEWC";

	public const string PrelimEstimateFirstLineWritten = "ESLI";

	public const string UpdEstimateFirstLineWritten = "FUPD";

	public const string RpdEstimateFirstLineWritten = "FRPD";

	public const string EstimateOfRecordCreated = "EORC";

	public const string PrelimSupplementCreated = "PSCR";

	public const string SupplementOfRecordCreated = "SORC";

	public const string EorFirstPrinted = "EIPR";

	public const string SorFirstPrinted = "SIPR";

	public const string AgreedPriceNotConfirmedForEstimate = "VWPU";

	public const string AgreedPriceConfirmedForEstimate = "VWPC";

	public const string AgreedPriceNotConfirmedForSupplement = "VWSU";

	public const string AgreedPriceConfirmedForSupplement = "VWSC";

	public const string AgreedPriceNotConfirmedForUpd = "VWUU";

	public const string AgreedPriceConfirmedForUpd = "VWUC";

	public const string VehicleOptionsChangedAfterStartingEstimate = "WOPC";

	public const string VehicleOptionsChangedAfterLockingEstimate = "OPAF";

	public const string VehicleOptionsChangedAfterLockingSupplement = "WFOS";

	public const string AdvisorReportOnEstimateRequested = "AURQ";

	public const string AdvisorReportOnEstimateReceived = "AURC";

	public const string ValuescopeSubmissionDone = "VVSU";

	public const string ValuationResponseAddedToWorkfile = "VWV2";

	public const string EmsTransactionApplied = "EMSI";

	public const string ScheduleOutDateChanged = "SODC";

	public const string ScheduleInRsmCreated = "SCHD";

	public const string AssignmentTypeChanged = "EATC";

	public const string EstimateReviewed = "INAP";

	public const string EstimateReportSent = "ECSN";

	public const string EstimateReportResent = "WFRR";

	public const string EstimateReportFileCreated = "ECOB";

	public const string ClaimSummarySent = "VCCS";

	public const string ClaimSummaryFileCreated = "CSOB";

	public const string ClaimSummaryResent = "VCCR";

	public const string PriorDamageReportSent = "VCUS";

	public const string ReportInOutBox = "RPOB";

	public const string FileReturnedEarly = "WFFR";

	public const string FileStoredEarly = "WFFS";

	public const string UpdReportFileCreated = "UPOB";

	public const string UpdReportResent = "VCUR";

	public const string RpdReportFileCreated = "RSOB";

	public const string RpdReportResent = "VCRR";

	public const string ImageWorkfileCreated = "IMOB";

	public const string ImagesResent = "WFIR";

	public const string WorkfileCopyResent = "WFCT";

	public const string WorkfileCopyInOutBox = "WFCO";

	public const string WorkfileInOutBox = "WFOB";

	public const string WorkfileSent = "WFSN";

	public const string WorkfileConverted = "WCVT";

	public const string WorkfileConvertedToRf = "WCRF";

	public const string WorkfileSentToRemote = "WFSR";

	public const string WorkfileSentToHost = "WFSH";

	public const string VisRequestSent = "VISS";

	public const string VisReceived = "VISR";

	public const string WorkfileReplicaImported = "WFDI";

	public const string RpsDataRequested = "RRPS";

	public const string RpsDataAdded = "RPLA";

	public const string RpsDataError = "RPER";

	[Obsolete("Cannot find any usage of this event in Desktop")]
	public const string RpsDataResent = "RPLS";

	public const string ClaimTypeConverted = "WCTC";

	public const string DateAssigned = "DTAS";

	public const string AssignmentRetrieved = "ARTV";

	public const string AssociatedNotesAdded = "ANAD";

	public const string MPLQuoteIDCreated = "MPLCC";

	public const string WorkfileMerged = "JOBM";

	public const string EstimateDeleted = "PEDL";

	public const string SupplementDeleted = "PSDL";

	public const string VehicleInCode = "ADO";

	public const string RepairsStartedCode1 = "ARS";

	public const string RepairsStartedCode2 = "RSMST";

	public const string RepairsStartedCode3 = "ST";

	public const string RepairsCompleted1 = "ARX";

	public const string RepairsCompleted2 = "RSMCL";

	public const string RepairsCompleted3 = "CL";

	public const string VehicleOutCode = "AVP";

	public const string VehicleInDescription = "Vehicle In";

	public const string VehicleOutDescription = "Vehicle Out";

	public const string PromiseDateCode = "APD";

	private static readonly string[] _mileStoneCodes;

	static WorkfileEventCodes()
	{
		_mileStoneCodes = new string[8] { "ADO", "ARS", "RSMST", "ST", "ARX", "RSMCL", "CL", "AVP" };
	}

	public static bool IsMilestoneEvent(string code)
	{
		return _mileStoneCodes.Contains(code);
	}

	public static bool IsRepairCompletedEvent(string code)
	{
		if (!(code == "ARX") && !(code == "RSMCL"))
		{
			return code == "CL";
		}
		return true;
	}

	public static bool IsPromiseDateEvent(string code)
	{
		return code == "APD";
	}

	public static bool IsVehicleInEvent(string eventCode)
	{
		eventCode = eventCode ?? string.Empty;
		return eventCode == "ADO";
	}

	public static bool IsRepairStartedEvent(string eventCode)
	{
		eventCode = eventCode ?? string.Empty;
		if (!(eventCode == "ARS") && !(eventCode == "RSMST"))
		{
			return eventCode == "ST";
		}
		return true;
	}

	public static bool IsVehicleOutEvent(string eventCode)
	{
		eventCode = eventCode ?? string.Empty;
		return eventCode == "AVP";
	}
}
