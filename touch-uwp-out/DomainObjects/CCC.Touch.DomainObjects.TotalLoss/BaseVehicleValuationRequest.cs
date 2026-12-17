using System;

namespace CCC.Touch.DomainObjects.TotalLoss;

public abstract class BaseVehicleValuationRequest
{
	public TotalLossUserProfile UserProfile { get; set; }

	public string Zip { get; set; }

	public string SalvageName { get; set; }

	public bool IsPriceTrends { get; set; }

	public bool PriceTrendsSpecified { get; set; }

	public bool IsVehicleHistory { get; set; }

	public bool VehicleHistorySpecified { get; set; }

	public bool IsRecallInfo { get; set; }

	public bool RecallInfoSpecified { get; set; }

	public string Instructions { get; set; }

	public string QuickCommNoteText { get; set; }

	public string VehValNumber { get; set; }

	public DateTime VehValDate { get; set; }

	public bool VehValDateSpecified { get; set; }

	public int ValueResponseIndicator { get; set; }

	public bool ResponseIndicatorSpecified { get; set; }

	public bool IsSubmitted { get; set; }

	public bool SubmittedSpecified { get; set; }

	public bool IsLeasedVehicle { get; set; }

	public bool LeasedVehicleSpecified { get; set; }

	public bool IsThirdParty { get; set; }

	public bool IsSendWFforTL { get; set; }

	public bool SendWFforTLSpecified { get; set; }

	public bool IsSendDeductible { get; set; }

	public bool SendDeductibleSpecified { get; set; }

	public string UserTax { get; set; }

	public bool IsUserTaxOverride { get; set; }

	public bool UserTaxOverrideSpecified { get; set; }

	public EquipmentItem[] EquipmentList { get; set; }

	public string ValuationUniqueReferenceId { get; set; }
}
