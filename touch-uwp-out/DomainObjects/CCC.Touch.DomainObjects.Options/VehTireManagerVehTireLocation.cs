using System.CodeDom.Compiler;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[XmlType(AnonymousType = true, Namespace = "http://www.cccis.com/Pathways/Workfile")]
public enum VehTireManagerVehTireLocation
{
	LEFT_FRONT,
	RIGHT_FRONT,
	LEFT_REAR,
	RIGHT_REAR,
	SPARE
}
