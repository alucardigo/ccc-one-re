using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Contacts;

public enum ContactAddressType
{
	[XmlEnumSerialization("NONE")]
	[Display(Description = "None", Name = "None")]
	None,
	[XmlEnumSerialization("HOME")]
	[Display(Description = "Home", Name = "Home")]
	Home,
	[XmlEnumSerialization("MAILING")]
	[Display(Description = "Mailing", Name = "Mailing")]
	Mailing,
	[XmlEnumSerialization("OFFICE")]
	[Display(Description = "Work", Name = "Work")]
	Work,
	[XmlEnumSerialization("STREET")]
	[Display(Description = "Street", Name = "Street")]
	Street,
	[XmlEnumSerialization("OTHER")]
	[Display(Description = "Other", Name = "Other")]
	Other
}
