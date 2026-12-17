using System;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.DomainObjects.Insurance;

namespace CCC.Touch.DomainObjects.Workfile;

[DataContract(Name = "l")]
public sealed class WorkfileLinkDetail
{
	[DataMember(Name = "i")]
	public long WorkfileId { get; set; }

	[DataMember(Name = "g")]
	public WorkfileStage Stage { get; set; }

	[DataMember(Name = "es")]
	public string EstimateSourceVendorCode { get; set; }

	[DataMember(Name = "n")]
	public string RepairOrderNumber { get; set; }

	[DataMember(Name = "o")]
	public ContactSimple Owner { get; set; }

	[DataMember(Name = "lh")]
	public decimal? EstimateTotalLaborHours { get; set; }

	[DataMember(Name = "ga")]
	public decimal? EstimateGrossAmount { get; set; }

	[DataMember(Name = "p")]
	public PayerType? Payer { get; set; }

	[DataMember(Name = "cd")]
	public DateTime CreatedDateTime { get; set; }

	[DataMember(Name = "s")]
	public WorkfileStatus Status { get; set; }
}
