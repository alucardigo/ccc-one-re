using CCC.APD.Estimating.DomainObjects;

namespace CCC.Touch.DomainObjects.Vehicle;

public sealed class VehicleDescription
{
	public string BodyStyle { get; set; }

	public string BodyStyleCode { get; set; }

	public MotorChapterOrigin ChapterOrigin { get; set; }

	public Condition Condition { get; set; }

	public string Engine { get; set; }

	public string EngineCode { get; set; }

	public string Make { get; set; }

	public string Model { get; set; }

	public string ModelCode { get; set; }

	public string ModelNumber { get; set; }

	public string MotorChapterID { get; set; }

	public string MotorSubID { get; set; }

	public string Region { get; set; }

	public decimal? RegionalValue { get; set; }

	public string StandardOptionsId { get; set; }

	public string StandardOptionsString { get; set; }

	public string StandardVehicleID { get; set; }

	public string VehicleType { get; set; }

	public bool VinDecodeError { get; set; }

	public short? Year { get; set; }

	public RecallNoticeCollection RecallNotices { get; set; }

	public override bool Equals(object obj)
	{
		if (!(obj is VehicleDescription vehicleDescription))
		{
			return false;
		}
		return StandardVehicleID == vehicleDescription.StandardVehicleID;
	}

	public override int GetHashCode()
	{
		return ("NONE~" + StandardVehicleID).GetHashCode();
	}
}
