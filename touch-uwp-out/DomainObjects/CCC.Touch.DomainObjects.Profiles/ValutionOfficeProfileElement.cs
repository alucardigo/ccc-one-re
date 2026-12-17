using System;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class ValutionOfficeProfileElement
{
	public string OfficeId { get; set; }

	public string DisplayName { get; set; }

	public string ReferenceId { get; set; }

	public bool Default { get; set; }

	public bool Active { get; set; }

	public DateTime? LastUpdated { get; set; }

	public bool ReturnValuations { get; set; }
}
