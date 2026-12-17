using System;
using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class WorkfileSearchResult
{
	[DataMember(Name = "n")]
	public List<WorkfileNote> Notes = new List<WorkfileNote>();

	[DataMember(Name = "id")]
	public long WorkfileId { get; set; }

	[DataMember(Name = "p")]
	public WorkfilePriority Priority { get; set; }

	[DataMember(Name = "l")]
	public string LocationId { get; set; }

	[DataMember(Name = "lc")]
	public string LocationName { get; set; }

	[DataMember(Name = "re")]
	public long? RecommendedEstimateID { get; set; }

	[DataMember(Name = "ppc")]
	public bool PartPriceChangeExists { get; set; }

	[DataMember(Name = "e")]
	public long? EstimateID { get; set; }

	[DataMember(Name = "ln")]
	public bool IsLinked { get; set; }

	[DataMember(Name = "tl")]
	public bool IsTotalLoss { get; set; }

	[DataMember(Name = "c")]
	public DateTime CreatedDateTime { get; set; }

	[DataMember(Name = "x")]
	public DateTime? ClosedDateTime { get; set; }

	[DataMember(Name = "wn")]
	public string WorkfileNumber { get; set; }

	[DataMember(Name = "oc")]
	public Contact VehicleOwnerContact { get; set; }

	[DataMember(Name = "sw")]
	public string ServiceWriterDisplayName { get; set; }

	[DataMember(Name = "i")]
	public string InsuranceCompanyName { get; set; }

	[DataMember(Name = "d")]
	public decimal? Deductible { get; set; }

	[DataMember(Name = "cn")]
	public string ClaimNumber { get; set; }

	[DataMember(Name = "a")]
	public string AdjusterName { get; set; }

	[DataMember(Name = "ap")]
	public string AdjusterPhoneNumber { get; set; }

	[DataMember(Name = "ae")]
	public string AdjusterPhoneExtension { get; set; }

	[DataMember(Name = "pt")]
	public ContactPhoneType? AdjusterPhoneType { get; set; }

	[DataMember(Name = "s")]
	public WorkfileStage Stage { get; set; }

	[DataMember(Name = "f")]
	public WorkfileStatus FileStatus { get; set; }

	[DataMember(Name = "h")]
	public string HatNumber { get; set; }

	[DataMember(Name = "vn")]
	public string VehicleVin { get; set; }

	[DataMember(Name = "y")]
	public short? VehicleYear { get; set; }

	[DataMember(Name = "m")]
	public string VehicleMake { get; set; }

	[DataMember(Name = "md")]
	public string VehicleModel { get; set; }

	[DataMember(Name = "li")]
	public string VehicleLicenseNumber { get; set; }

	[DataMember(Name = "ec")]
	public string VehicleExteriorColor { get; set; }

	[DataMember(Name = "g")]
	public decimal? EstimateGrossTotalAmount { get; set; }

	[DataMember(Name = "cp")]
	public decimal? EstimateCustomerPayAmount { get; set; }

	[DataMember(Name = "ip")]
	public decimal? EstimateInsurancePayAmount { get; set; }

	[DataMember(Name = "lh")]
	public decimal? EstimateTotalLaborHours { get; set; }

	[DataMember(Name = "v")]
	public string EstimateSourceVendorCode { get; set; }

	[DataMember(Name = "sn")]
	public string EstimateSupplementNumber { get; set; }

	[DataMember(Name = "lk")]
	public bool? IsEstimateLocked { get; set; }

	[DataMember(Name = "vi")]
	public DateTime? VehicleInDateTime { get; set; }

	[DataMember(Name = "ii")]
	public bool? IsVehicleIn { get; set; }

	[DataMember(Name = "vs")]
	public DateTime? RepairStartedDateTime { get; set; }

	[DataMember(Name = "is")]
	public bool? IsRepairStarted { get; set; }

	[DataMember(Name = "vc")]
	public DateTime? RepairCompletedDateTime { get; set; }

	[DataMember(Name = "ic")]
	public bool? IsRepairCompleted { get; set; }

	[DataMember(Name = "vo")]
	public DateTime? VehicleOutDateTime { get; set; }

	[DataMember(Name = "io")]
	public bool? IsVehicleOut { get; set; }

	[DataMember(Name = "rp")]
	public string CurrentRepairPhaseName { get; set; }

	[DataMember(Name = "pp")]
	public Guid? PrimaryPhotoGuid { get; set; }

	[DataMember(Name = "ex")]
	public bool IsExternal { get; set; }

	[DataMember(Name = "au")]
	public bool IsAssignmentUpdated { get; set; }

	[DataMember(Name = "ac")]
	public bool IsAssignmentCancelled { get; set; }

	[DataMember(Name = "le")]
	public bool LinesExist { get; set; }

	[DataMember(Name = "at")]
	public AssignmentType? AssignmentType { get; set; }

	[DataMember(Name = "os")]
	public bool IsOpenShop { get; set; }
}
