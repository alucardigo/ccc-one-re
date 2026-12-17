using System.ComponentModel.DataAnnotations;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

public enum RacegLaborType
{
	[Display(Name = "Mechanical")]
	[DataMember(Name = "M")]
	[XmlEnumSerialization("LBRMECHANICAL")]
	Mechanical = 77,
	[Display(Name = "Structural")]
	[DataMember(Name = "S")]
	[XmlEnumSerialization("LBRSTRUCTURAL")]
	Structural = 83,
	[Display(Name = "Body")]
	[DataMember(Name = "-")]
	[XmlEnumSerialization("LBRBODY")]
	Body = 45
}
