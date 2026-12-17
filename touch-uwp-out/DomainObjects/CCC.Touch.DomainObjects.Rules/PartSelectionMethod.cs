using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rules;

public enum PartSelectionMethod
{
	[XmlEnumSerialization("AUTOSELECT")]
	[Display(Name = "Automatically Select", ShortName = "Automatically Select")]
	AutoSelect = 1,
	[XmlEnumSerialization("AUTOLIST")]
	[Display(Name = "Automatically List", ShortName = "Automatically List")]
	AutoList,
	[XmlEnumSerialization("MANUALLIST")]
	[Display(Name = "Manually List", ShortName = "Manually List")]
	ManualList,
	[XmlEnumSerialization("PROMPT")]
	Prompt,
	[XmlEnumSerialization("NOSELECT")]
	[Display(ShortName = "Automatically Select")]
	NoSelect
}
