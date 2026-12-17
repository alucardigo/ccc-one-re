using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Contacts;

public enum ContactPhoneType
{
	[XmlEnumSerialization("NONE")]
	[Display(Name = "None")]
	None = 0,
	[XmlEnumSerialization("EVENING")]
	[Display(Name = "Evening")]
	Evening = 1,
	[XmlEnumSerialization("BUSINESS")]
	[Display(Name = "Business")]
	Business = 2,
	[XmlEnumSerialization("CELLULAR")]
	[Display(Name = "Cell")]
	Cellular = 3,
	[XmlEnumSerialization("FAX")]
	[Display(Name = "Fax")]
	Fax = 4,
	[XmlEnumSerialization("DAY")]
	[Display(Name = "Day")]
	Day = 6,
	[XmlEnumSerialization("OTHER")]
	[Display(Name = "Other")]
	Other = 8
}
