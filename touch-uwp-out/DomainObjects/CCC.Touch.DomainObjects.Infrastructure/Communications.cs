using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("wsdl", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType("Communications", Namespace = "http://services.mycccportal.com/SOA/commontypes")]
public class Communications
{
	public CommPhone CommPhone { get; set; }

	[XmlElement(DataType = "anyURI")]
	public string CommEmail { get; set; }

	public AddressType Address { get; set; }

	[XmlElement(DataType = "anyURI")]
	public string Website { get; set; }

	public bool PreferredInd { get; set; }

	[XmlIgnore]
	public bool PreferredIndSpecified { get; set; }

	[XmlAnyElement]
	public XElement[] Any { get; set; }
}
