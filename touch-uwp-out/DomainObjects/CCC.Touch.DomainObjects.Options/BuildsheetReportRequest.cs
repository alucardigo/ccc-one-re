using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/VehicleOptionsReportService/Types")]
[XmlRoot("VehicleOptionsReportRequest", Namespace = "http://services.mycccportal.com/VehicleOptionsReportService/Types", IsNullable = false)]
public class BuildsheetReportRequest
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
