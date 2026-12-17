using System;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class ProfileComponentParameters
{
	public ProfileType ProfileType { get; private set; }

	public ProfileComponentParametersInsurance InsuranceParamters { get; private set; }

	public ProfileComponentParametersClaimOffice ClaimOfficeParameters { get; private set; }

	public ProfileComponentParametersRepairFacility RepairFacilityParameters { get; private set; }

	public ProfileComponentParameters(ProfileType profileType, string routingCode, string carrierCode, string claimOfficeCode = null, long? locationID = null)
	{
		ProfileType = profileType;
		switch (profileType)
		{
		case ProfileType.InsuranceCompany:
			InsuranceParamters = new ProfileComponentParametersInsurance(routingCode, carrierCode);
			break;
		case ProfileType.ClaimOffice:
			ClaimOfficeParameters = new ProfileComponentParametersClaimOffice(routingCode, carrierCode, claimOfficeCode, locationID);
			break;
		case ProfileType.RepairFacility:
			RepairFacilityParameters = new ProfileComponentParametersRepairFacility(locationID);
			break;
		default:
			throw new ArgumentOutOfRangeException("profileType");
		}
	}
}
