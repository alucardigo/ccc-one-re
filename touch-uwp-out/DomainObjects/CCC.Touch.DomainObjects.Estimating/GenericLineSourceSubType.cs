using System.Runtime.Serialization;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

[DataContract(Name = "GENERICLINESOURCESUBTYPE")]
public enum GenericLineSourceSubType
{
	[DataMember(Name = "ESTGENELINESOURCSUBTYPENONE")]
	[XmlEnumSerialization("ESTGENELINESOURCSUBTYPENONE")]
	None,
	[DataMember(Name = "ESTRACEGLABORADD")]
	[XmlEnumSerialization("ESTRACEGLABORADD")]
	RaceGLaborAdd,
	[DataMember(Name = "ESTSUBLETGLASSLABOR")]
	[XmlEnumSerialization("ESTSUBLETGLASSLABOR")]
	SubletGlassLaborAdd,
	[DataMember(Name = "ESTRACEGGUIDELABORADD")]
	[XmlEnumSerialization("ESTRACEGGUIDELABORADD")]
	RaceGGuideLaborAdd
}
