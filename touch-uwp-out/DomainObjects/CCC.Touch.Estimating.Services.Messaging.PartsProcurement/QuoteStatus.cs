using System.CodeDom.Compiler;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/quote")]
public enum QuoteStatus
{
	Draft,
	Requested,
	Responded,
	Accepted,
	[XmlEnum("Partially Accepted")]
	PartiallyAccepted,
	Cancelled
}
