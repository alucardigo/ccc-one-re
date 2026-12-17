using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;
using CCC.Touch.DomainObjects.Options;

namespace CCC.Touch.DomainObjects.VehicleEquipment;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/VehicleOptionsReportService/Types")]
[XmlRoot("VehicleOptionsReportRequest", Namespace = "http://services.mycccportal.com/VehicleOptionsReportService/Types", IsNullable = false)]
public class VehicleOptionsReportRequest
{
	private VehicleSerializationType vehicleField;

	private ResponseFormat responseFormatField;

	public VehicleSerializationType Vehicle
	{
		get
		{
			return vehicleField;
		}
		set
		{
			vehicleField = value;
		}
	}

	public ResponseFormat ResponseFormat
	{
		get
		{
			return responseFormatField;
		}
		set
		{
			responseFormatField = value;
		}
	}
}
