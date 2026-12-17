namespace CCC.Touch.DomainObjects.Profiles;

public sealed class ProfileComponentParametersClaimOffice
{
	public string RoutingCompanyCode { get; private set; }

	public string CarrierCode { get; private set; }

	public string ClaimOfficeCode { get; private set; }

	public string LocationId { get; private set; }

	public ProfileComponentParametersClaimOffice(string routingCompanyCode, string carrierCode, string claimOfficeCode, long? locationId)
	{
		RoutingCompanyCode = routingCompanyCode;
		CarrierCode = carrierCode;
		ClaimOfficeCode = claimOfficeCode;
		LocationId = (locationId.HasValue ? locationId.Value.ToString() : string.Empty);
	}
}
