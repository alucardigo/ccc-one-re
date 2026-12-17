using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

public enum EstimateLineTagType
{
	[XmlEnumSerialization("NONE")]
	None,
	[XmlEnumSerialization("MOTORSIGN")]
	MotorSign,
	[XmlEnumSerialization("AMSIGN")]
	AftermarketSign,
	[XmlEnumSerialization("MANUALSIGN")]
	ManualSign,
	[XmlEnumSerialization("TILDESIGN")]
	TildeSign
}
