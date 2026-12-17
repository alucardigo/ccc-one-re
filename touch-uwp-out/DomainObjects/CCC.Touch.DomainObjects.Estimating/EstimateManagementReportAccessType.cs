using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

public enum EstimateManagementReportAccessType
{
	[XmlEnumSerialization("NONE")]
	None,
	[XmlEnumSerialization("RECPARTSELECTION")]
	RecycledPartSelection,
	[XmlEnumSerialization("RECONECOMPARISON")]
	RecycledOneComparison,
	[XmlEnumSerialization("RECMANYCOMPARISON")]
	RecycledManyComparision,
	[XmlEnumSerialization("AMSELECTION")]
	AftermarketSelection,
	[XmlEnumSerialization("OPTOEMSELECTION")]
	OptionalOEMSelection,
	[XmlEnumSerialization("RECONDSELECTION")]
	ReconditionSelection
}
