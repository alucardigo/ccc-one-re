using System.CodeDom.Compiler;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[XmlType("PartyType", Namespace = "http://services.mycccportal.com/BaseDigests")]
public enum PartyDigestPartyType
{
	DRP,
	DIA,
	DAP,
	FLA,
	STF,
	IAI,
	IAD,
	RFC,
	IAE,
	OTH
}
