using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("wsdl", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType("Address", Namespace = "http://services.mycccportal.com/SOA/commontypes")]
public class AddressType
{
	public string TypeOfAddress { get; set; }

	public string Address1 { get; set; }

	public string Address2 { get; set; }

	public string City { get; set; }

	public string StateProvince { get; set; }

	public string PostalCode { get; set; }

	public string CountryCode { get; set; }

	public string County { get; set; }

	[XmlAnyElement]
	public XElement[] Any { get; set; }
}
