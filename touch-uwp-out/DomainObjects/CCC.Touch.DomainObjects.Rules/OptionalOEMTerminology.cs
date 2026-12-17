using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rules;

public enum OptionalOEMTerminology
{
	[XmlEnumSerialization("Opt OEM")]
	[Display(Name = "Opt OEM", ShortName = "Opt OEM")]
	OptOEM,
	[XmlEnumSerialization("Alt OEM")]
	[Display(Name = "Alt OEM", ShortName = "Alt OEM")]
	AltOEM,
	[XmlEnumSerialization("OEM")]
	[Display(Name = "OEM", ShortName = "OEM")]
	OEM,
	[XmlEnumSerialization("Non OEM")]
	[Display(Name = "Non OEM", ShortName = "Non OEM")]
	NonOEM
}
