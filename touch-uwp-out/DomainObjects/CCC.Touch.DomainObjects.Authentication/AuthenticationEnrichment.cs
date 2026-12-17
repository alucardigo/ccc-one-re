namespace CCC.Touch.DomainObjects.Authentication;

public sealed class AuthenticationEnrichment
{
	public EnrichmentUser User { get; set; }

	public EnrichmentCompany Company { get; set; }

	public int[] RoleIds { get; set; }

	public AuthenticationEnrichment()
	{
		User = new EnrichmentUser();
		Company = new EnrichmentCompany();
	}
}
