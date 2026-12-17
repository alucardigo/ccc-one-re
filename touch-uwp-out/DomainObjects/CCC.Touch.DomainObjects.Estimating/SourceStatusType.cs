using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

public enum SourceStatusType
{
	[XmlEnumSerialization("NOTSOURCED")]
	NotSourced,
	[XmlEnumSerialization("SOURCED")]
	Sourced
}
