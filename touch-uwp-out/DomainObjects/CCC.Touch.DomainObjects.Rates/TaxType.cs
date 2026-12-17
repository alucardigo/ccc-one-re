using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rates;

public enum TaxType
{
	[Display(Name = "Sales")]
	[XmlEnumSerialization("SALES")]
	Sales,
	[Display(Name = "Total Loss")]
	[XmlEnumSerialization("TOTALLOSS")]
	TotalLoss,
	[Display(Name = "Municipal")]
	[XmlEnumSerialization("MUNICIPAL")]
	Municipal,
	[Display(Name = "County")]
	[XmlEnumSerialization("COUNTY")]
	County,
	[Display(Name = "Other 1")]
	[XmlEnumSerialization("OTHER1")]
	Other1,
	[Display(Name = "Other 2")]
	[XmlEnumSerialization("OTHER2")]
	Other2
}
