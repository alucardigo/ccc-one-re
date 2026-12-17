using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

public enum PriceAdjustmentType
{
	[XmlEnumSerialization("NONE")]
	None,
	[XmlEnumSerialization("MARKUP")]
	Markup,
	[XmlEnumSerialization("DISCOUNT")]
	Discount,
	[XmlEnumSerialization("BETTERMENT")]
	Betterment,
	[XmlEnumSerialization("MARKUP_RECY_PART")]
	MarkupRecycledPart
}
