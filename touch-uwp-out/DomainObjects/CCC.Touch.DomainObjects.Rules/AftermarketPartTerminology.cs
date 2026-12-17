using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rules;

public enum AftermarketPartTerminology
{
	[XmlEnumSerialization("A/M")]
	[Display(Name = "A/M", ShortName = "A/M")]
	Aftermarket,
	[XmlEnumSerialization("Qual Repl Parts")]
	[Display(Name = "Qual Repl Parts", ShortName = "Qual Repl Parts")]
	QualityReplacementParts,
	[XmlEnumSerialization("Comp Repl Parts")]
	[Display(Name = "Comp Repl Parts", ShortName = "Comp Repl Parts")]
	CompetitiveReplacementParts,
	[XmlEnumSerialization("Non OEM")]
	[Display(Name = "Non OEM", ShortName = "Non OEM")]
	NonOEM
}
