using System.Runtime.Serialization;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

[DataContract(Name = "GENERICLINESOURCETYPE")]
public enum GenericLineSourceType
{
	[DataMember(Name = "NONE")]
	[XmlEnumSerialization("NONE")]
	None,
	[DataMember(Name = "MANUAL")]
	[XmlEnumSerialization("MANUAL")]
	Manual,
	[DataMember(Name = "HEADER")]
	[XmlEnumSerialization("HEADER")]
	Header,
	[DataMember(Name = "DATABASE")]
	[XmlEnumSerialization("DATABASE")]
	Database,
	[DataMember(Name = "MANUALADD")]
	[XmlEnumSerialization("MANUALADD")]
	ManualAdd
}
