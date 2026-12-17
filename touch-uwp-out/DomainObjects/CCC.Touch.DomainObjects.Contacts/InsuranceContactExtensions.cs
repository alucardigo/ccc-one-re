using System;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Contacts;

public static class InsuranceContactExtensions
{
	public static bool IsForInsuranceCompany(this InsuranceContact contact, string companyCode)
	{
		Guard.AssertIsValidString("companyCode", companyCode, 2, 4);
		if (contact != null && contact.InsuranceData != null && contact.InsuranceData.InsuranceCompany != null && !string.IsNullOrWhiteSpace(contact.InsuranceData.InsuranceCompany.RoutingCompanyCode))
		{
			return contact.InsuranceData.InsuranceCompany.RoutingCompanyCode.Equals(companyCode, StringComparison.CurrentCultureIgnoreCase);
		}
		return false;
	}

	public static bool IsForClaimOffice(this InsuranceContact contact)
	{
		if (contact != null && contact.InsuranceData != null && contact.InsuranceData.ClaimOffice != null)
		{
			return !string.IsNullOrEmpty(contact.InsuranceData.ClaimOffice.ClaimOfficeID);
		}
		return false;
	}

	public static bool IsExternalAssignment(this InsuranceContact contact)
	{
		if (contact != null && contact.InsuranceData != null)
		{
			return contact.InsuranceData.AssignmentType == AssignmentType.External;
		}
		return false;
	}
}
