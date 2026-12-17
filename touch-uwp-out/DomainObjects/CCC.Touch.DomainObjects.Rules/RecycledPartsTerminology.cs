using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rules;

public enum RecycledPartsTerminology
{
	[XmlEnumSerialization("LKQ")]
	[Display(Name = "LKQ", ShortName = "LKQ")]
	Lkq,
	[XmlEnumSerialization("Qual Recy Parts")]
	[Display(Name = "Qual Recy Parts", ShortName = "Qual Recy Parts")]
	QualityRecycledParts,
	[XmlEnumSerialization("RCY")]
	[Display(Name = "RCY", ShortName = "RCY")]
	Recycled,
	[XmlEnumSerialization("USED")]
	[Display(Name = "USED", ShortName = "USED")]
	Used
}
