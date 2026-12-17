using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rates;

public enum RateHistoryType
{
	[XmlEnumSerialization("BOTLINEDISC")]
	[Display(Description = "Bottom Line Discount")]
	BottomLineDiscount,
	[XmlEnumSerialization("DOMPARTDISC")]
	[Display(Name = "Domestic Part Discount")]
	DomesticPartDiscount,
	[XmlEnumSerialization("FORPARTDISC")]
	[Display(Name = "Foreign Part Discount")]
	ForeignPartDiscount,
	[XmlEnumSerialization("GLSPARTDISC")]
	[Display(Name = "Glass Part Discount")]
	GlassPartDiscount,
	[XmlEnumSerialization("PARTSMARKUP")]
	[Display(Name = "Parts Markup")]
	PartsMarkup,
	[XmlEnumSerialization("DEDUCTIBLE")]
	[Display(Name = "Deductible")]
	Deductible,
	[XmlEnumSerialization("INSURERPREPAID")]
	[Display(Name = "Insured Prepaid")]
	InsuredPrepaid,
	[XmlEnumSerialization("APPLIEDDEDUCTIBLECREDIT")]
	[Display(Name = "Applied Deductible Credit")]
	AppliedDeductibleCredit
}
