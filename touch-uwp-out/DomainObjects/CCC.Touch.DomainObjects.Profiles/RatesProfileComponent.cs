using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class RatesProfileComponent
{
	public RateStructCollection RateStructs { get; set; }

	public string CurrentRateTableType { get; set; }

	public string CurrentRateTableCode { get; set; }

	public string DefaultVehicleCode { get; set; }

	public string DefaultMotorCycleCode { get; set; }
}
