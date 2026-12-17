using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("wsdl", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/SOA/commontypes")]
public class CommPhone
{
	public string TypeOfContactPhone { get; set; }

	public string PhoneNumber { get; set; }

	[XmlAnyElement]
	public XElement[] Any { get; set; }
}
