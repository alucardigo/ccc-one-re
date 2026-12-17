using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rates;

public enum PanelType
{
	[XmlEnumSerialization("Other")]
	[Display(Name = "Other", Order = 7)]
	Other,
	[XmlEnumSerialization("Hood")]
	[Display(Name = "Hood", Order = 0)]
	Hood,
	[XmlEnumSerialization("Fender")]
	[Display(Name = "Fender", Order = 1)]
	Fender,
	[XmlEnumSerialization("Roof")]
	[Display(Name = "Roof", Order = 2)]
	Roof,
	[XmlEnumSerialization("Door")]
	[Display(Name = "Door", Order = 3)]
	Door,
	[XmlEnumSerialization("Quarter Panel")]
	[Display(Name = "Quarter Panel", Order = 4)]
	QuarterPanel,
	[XmlEnumSerialization("Trunk Lid")]
	[Display(Name = "Trunk Lid", Order = 5)]
	TrunkLid,
	[XmlEnumSerialization("Cowl")]
	[Display(Name = "Cowl", Order = 6)]
	Cowl
}
