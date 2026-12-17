using System;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class InsuranceCompanyProfileComponent
{
	public CompanyType TypeOf { get; set; }

	public string Id { get; set; }

	public string Code { get; set; }

	public string Name { get; set; }

	public DateTime LastUpdateDate { get; set; }
}
