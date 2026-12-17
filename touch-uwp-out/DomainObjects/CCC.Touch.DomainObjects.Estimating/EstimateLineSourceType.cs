using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

public enum EstimateLineSourceType
{
	[XmlEnumSerialization("NOTHING")]
	Nothing,
	[XmlEnumSerialization("AUTOMATED")]
	Automated,
	[XmlEnumSerialization("DATABASEPART")]
	DatabasePart,
	[XmlEnumSerialization("DATABASEOPER")]
	DatabaseOperation,
	[XmlEnumSerialization("DATABASEADD")]
	DatabaseAdd,
	[XmlEnumSerialization("MANUAL")]
	ManualPart,
	[XmlEnumSerialization("HEADER")]
	Header,
	[XmlEnumSerialization("MANUALADD")]
	ManualAdd
}
