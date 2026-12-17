using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("wsdl", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/SOA/commontypes")]
public class PersonName
{
	public string NamePrefix { get; set; }

	public string FirstName { get; set; }

	[XmlElement("MiddleName")]
	public string[] MiddleName { get; set; }

	public string LastName { get; set; }

	public string NameSuffix { get; set; }

	[XmlElement("DisplayName")]
	public string[] DisplayName { get; set; }

	[XmlAnyElement]
	public XElement[] Any { get; set; }
}
