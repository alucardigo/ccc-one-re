using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("wsdl", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/SOA/commontypes")]
public class IDInfo
{
	public string IDQualifierCode { get; set; }

	public string IDNum { get; set; }

	[XmlAnyElement]
	public XElement[] Any { get; set; }
}
