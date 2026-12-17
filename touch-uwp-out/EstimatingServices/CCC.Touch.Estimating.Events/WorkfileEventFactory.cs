using CCC.Touch.DomainObjects.EventLog;
using CCC.Touch.DomainObjects.User;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Estimating.Events;

internal class WorkfileEventFactory
{
	public static ClaimEvent EorCreated(WorkerPrincipal workerPrincipal, bool isTotalLossThresholdReached)
	{
		ClaimEvent claimEvent = workerPrincipal.CreateClaimEvent();
		string text = (isTotalLossThresholdReached ? "Total loss threshold reached." : string.Empty);
		claimEvent.Code = "EORC";
		claimEvent.Description = "Estimate of Record created." + text;
		return claimEvent;
	}

	public static ClaimEvent EstimateDeleted(WorkerPrincipal workerPrincipal)
	{
		ClaimEvent claimEvent = workerPrincipal.CreateClaimEvent();
		claimEvent.Code = "PEDL";
		claimEvent.Description = "Preliminary Estimate deleted.";
		return claimEvent;
	}

	public static ClaimEvent PrelimFirstLine(WorkerPrincipal workerPrincipal)
	{
		ClaimEvent claimEvent = workerPrincipal.CreateClaimEvent();
		claimEvent.Code = "ESLI";
		claimEvent.Description = "First preliminary estimate line written.";
		return claimEvent;
	}

	public static ClaimEvent PrelimSupplementCreated(WorkerPrincipal workerPrincipal, int supplementNumber)
	{
		Guard.Require(supplementNumber > 0, "SupplementNumber");
		ClaimEvent claimEvent = workerPrincipal.CreateClaimEvent();
		claimEvent.Code = "PSCR";
		claimEvent.Description = "Preliminary Supplement " + supplementNumber + " Created.";
		return claimEvent;
	}

	public static ClaimEvent RpdFirstLine(WorkerPrincipal workerPrincipal)
	{
		ClaimEvent claimEvent = workerPrincipal.CreateClaimEvent();
		claimEvent.Code = "FRPD";
		claimEvent.Description = "First RPD estimate line written.";
		return claimEvent;
	}

	public static ClaimEvent SupplementDeleted(WorkerPrincipal workerPrincipal, int supplementNumber)
	{
		Guard.Require(supplementNumber > 0, "SupplementNumber");
		ClaimEvent claimEvent = workerPrincipal.CreateClaimEvent();
		claimEvent.Code = "PSDL";
		claimEvent.Description = "Preliminary Supplement " + supplementNumber + " deleted.";
		return claimEvent;
	}

	public static ClaimEvent SupplementOfRecordCreated(WorkerPrincipal workerPrincipal, int supplementNumber, bool isTotalLossThresholdReached)
	{
		Guard.Require(supplementNumber > 0, "SupplementNumber");
		ClaimEvent claimEvent = workerPrincipal.CreateClaimEvent();
		string text = (isTotalLossThresholdReached ? "Total loss threshold reached." : string.Empty);
		claimEvent.Code = "SORC";
		claimEvent.Description = "Supplement of Record " + supplementNumber + " created. " + text;
		claimEvent.Note = "Workfile type changed from Internal to External.";
		return claimEvent;
	}

	public static ClaimEvent UpdFirstLine(WorkerPrincipal workerPrincipal)
	{
		ClaimEvent claimEvent = workerPrincipal.CreateClaimEvent();
		claimEvent.Code = "FUPD";
		claimEvent.Description = "First UPD estimate line written.";
		return claimEvent;
	}
}
