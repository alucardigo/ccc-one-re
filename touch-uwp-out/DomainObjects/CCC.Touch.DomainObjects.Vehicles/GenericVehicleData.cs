namespace CCC.Touch.DomainObjects.Vehicles;

public class GenericVehicleData
{
	public string MotorChapterId { get; set; }

	public string MotorSubId { get; set; }

	public string MakeCode { get; set; }

	public string ModelCode { get; set; }

	public string BodyStyleCode { get; set; }

	public string EngineCode { get; set; }

	public short? Year { get; set; }

	public string TypeCode { get; set; }

	public GenericVehicleData(string motorChapterId, string motorSubId, string makeCode, string modelCode, string bodyStyleCode, string engineCode, short? year, string typeCode)
	{
		MotorChapterId = motorChapterId;
		MotorSubId = motorSubId;
		MakeCode = makeCode;
		ModelCode = modelCode;
		BodyStyleCode = bodyStyleCode;
		EngineCode = engineCode;
		Year = year;
		TypeCode = typeCode;
	}
}
