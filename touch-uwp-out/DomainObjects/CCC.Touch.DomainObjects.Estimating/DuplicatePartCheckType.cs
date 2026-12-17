using System.Runtime.Serialization;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

[DataContract(Name = "ENUMDUPPARTCHECK")]
public enum DuplicatePartCheckType
{
	[DataMember(Name = "ESTNODUP")]
	[XmlEnumSerialization("ESTNODUP")]
	NoDuplicates,
	[DataMember(Name = "ESTDONTADDDUP")]
	[XmlEnumSerialization("ESTDONTADDDUP")]
	DontAddDuplicates,
	[DataMember(Name = "ESTDUPWARNING")]
	[XmlEnumSerialization("ESTDUPWARNING")]
	DuplicateWarning,
	[DataMember(Name = "ESTDONTCOMBINEWITHBLEND")]
	[XmlEnumSerialization("ESTDONTCOMBINEWITHBLEND")]
	DontCombineWithBlend
}
