using System;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Loss;

namespace CCC.Touch.DomainObjects.Workfile;

[DataContract]
public sealed class InsuranceInformation
{
	[DataMember(Name = "rc")]
	public string RoutingCompanyCode { get; set; }

	[DataMember(Name = "in")]
	public string InsuranceCompanyName { get; set; }

	[DataMember(Name = "ic")]
	public string InsuranceCompanyCode { get; set; }

	[DataMember(Name = "cc")]
	public string ClaimOfficeCode { get; set; }

	[DataMember(Name = "cn")]
	public string ClaimNumber { get; set; }

	[DataMember(Name = "pt")]
	public PayerType? PayerType { get; set; }

	[DataMember(Name = "dc")]
	public decimal? DeductibleCreditAmount { get; set; }

	[DataMember(Name = "ro")]
	public bool? ReplacementCostOption { get; set; }

	[DataMember(Name = "i")]
	public DateTime? AssignedDate { get; set; }

	[DataMember(Name = "a")]
	public AssignmentType AssignmentType { get; set; }

	[DataMember(Name = "w")]
	public WorkfileOrigin WorkfileOrigin { get; set; }

	[DataMember(Name = "ip")]
	public decimal? InsurerPrepaidAmount { get; set; }

	[DataMember(Name = "dt")]
	public InsuranceDeductibleType DeductibleType { get; set; }

	[DataMember(Name = "da")]
	public decimal? DeductibleAmount { get; set; }

	[DataMember(Name = "l")]
	public LossType? LossType { get; set; }

	[DataMember(Name = "dp")]
	public decimal? DeductiblePercent { get; set; }

	[IgnoreDataMember]
	public string ClaimOfficeName { get; set; }

	[IgnoreDataMember]
	public ContactAddress ClaimOfficeAddress { get; set; }

	[IgnoreDataMember]
	public DateTime? LossDate { get; set; }

	[IgnoreDataMember]
	public string EstimatorInstructions { get; set; }

	[IgnoreDataMember]
	public decimal DeductibleAmountAfterCredit
	{
		get
		{
			if (DeductibleAmount.HasValue)
			{
				return DeductibleAmount.Value - DeductibleCreditAmount.GetValueOrDefault();
			}
			return 0m;
		}
	}

	[IgnoreDataMember]
	public bool IsInsurancePay
	{
		get
		{
			if (PayerType.HasValue)
			{
				return PayerType == CCC.Touch.DomainObjects.Insurance.PayerType.InsuranceCompany;
			}
			return false;
		}
	}

	[IgnoreDataMember]
	public bool IsFromAssignment
	{
		get
		{
			if (AssignmentType != AssignmentType.None)
			{
				return WorkfileOrigin == WorkfileOrigin.External;
			}
			return false;
		}
	}

	[IgnoreDataMember]
	public bool IsInternalOrWarranty
	{
		get
		{
			if (PayerType.HasValue)
			{
				if (PayerType != CCC.Touch.DomainObjects.Insurance.PayerType.Internal)
				{
					return PayerType == CCC.Touch.DomainObjects.Insurance.PayerType.Warranty;
				}
				return true;
			}
			return false;
		}
	}

	[IgnoreDataMember]
	public ContactPhoneCollection ClaimOfficePhoneNumbers { get; set; }

	public InsuranceInformation()
	{
		ClaimOfficePhoneNumbers = new ContactPhoneCollection();
	}
}
