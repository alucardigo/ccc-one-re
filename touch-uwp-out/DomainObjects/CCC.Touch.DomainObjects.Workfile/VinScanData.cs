namespace CCC.Touch.DomainObjects.Workfile;

public sealed class VinScanData
{
	public string StandardVehicleId { get; private set; }

	public string VehicleType { get; private set; }

	public short? VinDecodeMessageId { get; private set; }

	public VinScanData()
	{
	}

	public VinScanData(string standardVehicleId, string vehicleType, short? vinDecodeMessageId)
	{
		StandardVehicleId = standardVehicleId;
		VehicleType = vehicleType;
		VinDecodeMessageId = vinDecodeMessageId;
	}
}
