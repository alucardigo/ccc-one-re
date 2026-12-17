using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

public enum EstimatePdrDentSizeType
{
	[XmlEnumSerialization("DIME")]
	DIME,
	[XmlEnumSerialization("NICKEL")]
	NICKEL,
	[XmlEnumSerialization("QUARTER")]
	QUARTER,
	[XmlEnumSerialization("HALFDOLLAR")]
	HALFDOLLAR,
	[XmlEnumSerialization("MAX_NUMBER_OF_SIZE")]
	MAX_NUMBER_OF_SIZE
}
