using System.Runtime.Serialization;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

[DataContract(Name = "CVACHECKTYPE")]
public enum CvaCheckType
{
	[DataMember(Name = "ALLOWCVACHECKING")]
	[XmlEnumSerialization("ALLOWCVACHECKING")]
	AllowCvaChecking,
	[DataMember(Name = "SELECTASSEMBLYPART")]
	[XmlEnumSerialization("SELECTASSEMBLYPART")]
	SelectAssemblyPart
}
