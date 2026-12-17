using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Insurance;

public enum InsuranceDeductibleType
{
	[XmlEnumSerialization("DOLLAR")]
	[Display(Name = "$")]
	Amount = 1,
	[XmlEnumSerialization("PERCENT")]
	[Display(Name = "%")]
	Percent
}
