using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

public enum EstimateLineType
{
	[XmlEnumSerialization("NONE")]
	EstimateLineTypeNone,
	[XmlEnumSerialization("UPD")]
	EstimateUpd,
	[XmlEnumSerialization("REG")]
	EstimateReg,
	[XmlEnumSerialization("RPD")]
	EstimateRpd
}
