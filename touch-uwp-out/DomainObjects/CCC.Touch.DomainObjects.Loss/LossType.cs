using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Loss;

public enum LossType
{
	[XmlEnumSerialization("UNKNOWN")]
	[Display(Name = "")]
	Unknown,
	[XmlEnumSerialization("C")]
	[Display(Name = "Collision")]
	Collision,
	[XmlEnumSerialization("M")]
	[Display(Name = "Comprehensive")]
	Comprehensive,
	[XmlEnumSerialization("L")]
	[Display(Name = "Liability")]
	Liability,
	[XmlEnumSerialization("O")]
	[Display(Name = "Other")]
	Other
}
