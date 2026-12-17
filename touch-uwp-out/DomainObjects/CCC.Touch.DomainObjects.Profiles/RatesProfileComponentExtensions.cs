using System.Linq;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Workfile;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Profiles;

public static class RatesProfileComponentExtensions
{
	public static RateStruct GetDefaultRateTable(this RatesProfileComponent ratesComponent, ClaimType claimType)
	{
		string rateCode = ((claimType == ClaimType.Motorcycle) ? ratesComponent.DefaultMotorCycleCode : ratesComponent.DefaultVehicleCode);
		string type = ((claimType == ClaimType.Motorcycle) ? ClaimType.Motorcycle.GetShortName() : ClaimType.Vehicle.GetShortName());
		return ratesComponent.RateStructs.Single((RateStruct r) => r.Type == type && r.Code == rateCode);
	}

	public static RateStruct GetCurrentRateTable(this RatesProfileComponent ratesComponent)
	{
		return ratesComponent.RateStructs.Single((RateStruct r) => r.Type == ratesComponent.CurrentRateTableType && r.Code == ratesComponent.CurrentRateTableCode);
	}
}
