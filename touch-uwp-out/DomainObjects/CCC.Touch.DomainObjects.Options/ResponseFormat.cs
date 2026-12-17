using System.CodeDom.Compiler;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[XmlType(Namespace = "http://services.mycccportal.com/VehicleOptionsReportService/Types")]
public enum ResponseFormat
{
	PDF,
	CCC,
	RAW
}
