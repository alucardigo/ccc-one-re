using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class ProfileComponentParametersInsurance
{
	public string RoutingCompanyCode { get; private set; }

	public string CarrierCode { get; private set; }

	public ProfileComponentParametersInsurance(string routingCompanyCode, string carrierCode)
	{
		Guard.RequireIsNotNull("RoutingCompanyCode", routingCompanyCode);
		RoutingCompanyCode = routingCompanyCode;
		Guard.RequireIsNotNull("CarrierCode", carrierCode);
		CarrierCode = carrierCode;
	}
}
