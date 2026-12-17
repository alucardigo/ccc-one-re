using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Profiles;

public enum CompanyType
{
	[XmlEnumSerialization("Unknown")]
	Unknown,
	[XmlEnumSerialization("Insurer")]
	Insurer,
	[XmlEnumSerialization("IndependentAppraiser")]
	IndependentAppraiser,
	[XmlEnumSerialization("Consolidator")]
	Consolidator
}
