using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rates;

public enum ChargeCategoryType
{
	[XmlEnumSerialization("LABOR")]
	[Display(Name = "Labor", GroupName = "Labor")]
	Labor,
	[XmlEnumSerialization("MATERIALS")]
	[Display(Name = "Materials", GroupName = "Materials")]
	Materials,
	[XmlEnumSerialization("PARTS")]
	[Display(Name = "Parts", GroupName = "Parts")]
	Parts,
	[XmlEnumSerialization("MISC")]
	[Display(Name = "Miscellaneous", GroupName = "Misc.")]
	Misc,
	[XmlEnumSerialization("MISC")]
	[Display(Name = "Taxes", GroupName = "None")]
	Taxes,
	[XmlEnumSerialization("MISC")]
	[Display(Name = "Adjustments", GroupName = "None")]
	Adjustments,
	[XmlEnumSerialization("MISC")]
	[Display(Name = "Customer Pay", GroupName = "None")]
	CustomerPay,
	[XmlEnumSerialization("MISC")]
	[Display(Name = "Insurance Pay", GroupName = "None")]
	InsurancePay,
	[XmlEnumSerialization("MISC")]
	[Display(Name = "Grand Totals", GroupName = "None")]
	GrandTotals,
	[XmlEnumSerialization("MISC")]
	[Display(Name = "Net Total", GroupName = "None")]
	NetTotal
}
