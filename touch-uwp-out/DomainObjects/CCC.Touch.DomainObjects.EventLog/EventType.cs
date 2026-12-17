using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.EventLog;

public enum EventType
{
	[XmlEnumSerialization("UNDEFINED")]
	Undefined,
	[XmlEnumSerialization("PREDEFINED")]
	Predefined,
	[XmlEnumSerialization("SYSTEM")]
	System
}
