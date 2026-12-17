using CCC.Touch.DomainObjects.Vehicle;

namespace CCC.Touch.DomainObjects;

public sealed class VinDecodeVehicleModel
{
	public string Vin { get; set; }

	public short? Year { get; set; }

	public string MakeCode { get; set; }

	public string ModelName { get; set; }

	public string ModelNumber { get; set; }

	public string GetDescription()
	{
		return VehicleDataUtility.GetDescription(Year, MakeCode, ModelName, string.Empty, string.Empty);
	}
}
