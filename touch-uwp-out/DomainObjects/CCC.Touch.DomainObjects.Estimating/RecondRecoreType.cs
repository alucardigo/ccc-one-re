using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

public enum RecondRecoreType
{
	[XmlEnumSerialization("NORECONDRECORE")]
	NoReconditionRecore,
	[XmlEnumSerialization("RECONDPART")]
	ReconditionPart,
	[XmlEnumSerialization("RECOREPART")]
	RecorePart
}
