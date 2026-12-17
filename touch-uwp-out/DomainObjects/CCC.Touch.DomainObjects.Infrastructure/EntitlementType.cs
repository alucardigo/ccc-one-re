using System;
using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("wsdl", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/IdM/entitlement")]
public class EntitlementType
{
	public string EntitlementID { get; set; }

	public string EntitlementDescription { get; set; }

	public string Status { get; set; }

	[XmlElement(DataType = "date")]
	public DateTime Expiration { get; set; }

	[XmlIgnore]
	public bool ExpirationSpecified { get; set; }

	[XmlAnyElement]
	public XElement[] Any { get; set; }
}
