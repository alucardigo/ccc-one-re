using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rules;

public enum SupplementReportFormat
{
	[XmlEnumSerialization("SUMMONLY")]
	[Display(Name = "Summary Only")]
	SummaryOnly,
	[XmlEnumSerialization("SUPPANDSUMM")]
	[Display(Name = "With Summary")]
	WithSummary,
	[XmlEnumSerialization("EITHER")]
	[Display(Name = "Either")]
	Either
}
