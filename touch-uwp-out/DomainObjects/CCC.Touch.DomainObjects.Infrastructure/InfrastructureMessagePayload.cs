using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("wsdl", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType("Payload", Namespace = "http://services.mycccportal.com/SOA/infrastructuremessage/v1")]
public class InfrastructureMessagePayload
{
	public ExtensionData ExtensionData { get; set; }

	[XmlElement(DataType = "base64Binary")]
	public byte[] Data { get; set; }

	public string CharacterData { get; set; }

	[XmlElement(DataType = "anyURI")]
	public string Reference { get; set; }

	[XmlAnyElement]
	public XElement[] Any { get; set; }
}
