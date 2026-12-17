using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Workfile;

public enum ClaimType
{
	[Display(Name = "Vehicle", ShortName = "VE")]
	[XmlEnumSerialization("VE")]
	Vehicle = 1,
	[Display(Name = "Bus", ShortName = "BS")]
	[XmlEnumSerialization("BS")]
	Bus,
	[Display(Name = "Emergency", ShortName = "EM")]
	[XmlEnumSerialization("EM")]
	Emergency,
	[Display(Name = "Heavy Equipment", ShortName = "HE")]
	[XmlEnumSerialization("HE")]
	HeavyEquipment,
	[Display(Name = "Heavy Truck", ShortName = "HT")]
	[XmlEnumSerialization("HT")]
	HeavyTruck,
	[Display(Name = "Motorcycle", ShortName = "MC")]
	[XmlEnumSerialization("MC")]
	Motorcycle,
	[Display(Name = "Other", ShortName = "OT")]
	[XmlEnumSerialization("OT")]
	Other,
	[Display(Name = "Recreational Vehicles Campers", ShortName = "RV")]
	[XmlEnumSerialization("RV")]
	RecreationalVehicles,
	[Display(Name = "Sport/Off Road", ShortName = "SR")]
	[XmlEnumSerialization("SR")]
	SportOffRoad,
	[Display(Name = "Structural", ShortName = "ST")]
	[XmlEnumSerialization("ST")]
	Structural,
	[Display(Name = "Trailer", ShortName = "TR")]
	[XmlEnumSerialization("TR")]
	Trailer,
	[Display(Name = "Watercraft", ShortName = "WC")]
	[XmlEnumSerialization("WC")]
	Watercraft
}
