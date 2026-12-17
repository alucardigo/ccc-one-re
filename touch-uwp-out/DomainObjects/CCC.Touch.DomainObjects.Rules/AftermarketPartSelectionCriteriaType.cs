using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rules;

public enum AftermarketPartSelectionCriteriaType
{
	[XmlEnumSerialization("SHOWNONE")]
	[Display(Name = "Show None", ShortName = "Show None")]
	ShowNone,
	[XmlEnumSerialization("SHOWALL")]
	[Display(Name = "Show All", ShortName = "Show All")]
	ShowAll,
	[XmlEnumSerialization("SHOWCAPA")]
	[Display(Name = "Show CAPA", ShortName = "Show CAPA")]
	ShowCAPA,
	[XmlEnumSerialization("SHOWMQVP")]
	[Display(Name = "Show MQVP", ShortName = "Show MQVP")]
	SHOWMQVP,
	[XmlEnumSerialization("SHOWCAPAORMQVP")]
	[Display(Name = "Show CAPA OR MQVP", ShortName = "Show CAPA OR MQVP")]
	SHOWCAPAORMQVP
}
