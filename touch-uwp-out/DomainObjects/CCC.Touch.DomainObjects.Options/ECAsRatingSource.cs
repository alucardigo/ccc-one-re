using System.CodeDom.Compiler;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[XmlType(AnonymousType = true, Namespace = "http://www.cccis.com/Pathways/Workfile")]
public enum ECAsRatingSource
{
	CLEARED,
	SET_FROM_OVERALL,
	SET_MANUALLY,
	SET_FROM_REFURB
}
