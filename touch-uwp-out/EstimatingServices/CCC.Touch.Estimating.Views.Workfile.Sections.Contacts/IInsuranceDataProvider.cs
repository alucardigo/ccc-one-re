using System;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Loss;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.Estimating.Views.Workfile.Sections.Contacts;

public interface IInsuranceDataProvider
{
	string InsuranceCompanyName { get; }

	string InsuranceCompanyCode { get; }

	string ClaimNumber { get; }

	decimal? DeductibleAmount { get; }

	decimal? DeductibleCreditAmount { get; }

	InsuranceDeductibleType? DeductibleType { get; }

	decimal? InsurerPrepaidAmount { get; }

	PayerType? PayerType { get; }

	LossType? LossType { get; }

	WorkfileOrigin WorkfileOrigin { get; }

	AssignmentType InsuranceAssignmentType { get; }

	DateTime? DateAssigned { get; }

	string RoutingCompanyCode { get; }

	string ClaimOfficeCode { get; }

	bool? ReplacementCostOption { get; }
}
