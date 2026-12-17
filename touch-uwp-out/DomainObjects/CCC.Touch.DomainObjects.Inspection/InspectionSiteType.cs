using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Inspection;

public enum InspectionSiteType
{
	[XmlEnumSerialization("UNDEFINED")]
	[Display(Name = "", Description = "Undefined")]
	Undefined,
	[XmlEnumSerialization("DRIVEIN")]
	[Display(Name = "Drive-in", Description = "Drive-in")]
	DriveIn,
	[XmlEnumSerialization("HOME")]
	[Display(Name = "Home", Description = "Home")]
	Home,
	[XmlEnumSerialization("NONDRIVEIN")]
	[Display(Name = "Non Drive-in", Description = "Non Drive-in")]
	NonDriveIn,
	[XmlEnumSerialization("OTHER")]
	[Display(Name = "Other", Description = "Other")]
	Other,
	[XmlEnumSerialization("REPAIRSHOP")]
	[Display(Name = "Repair Facility", Description = "Repair Facility")]
	RepairFacility,
	[XmlEnumSerialization("WORK")]
	[Display(Name = "Work", Description = "Work")]
	Work,
	[XmlEnumSerialization("VIRTUAL")]
	[Display(Name = "Virtual", Description = "Virtual")]
	Virtual,
	[XmlEnumSerialization("BIDREVIEW")]
	[Display(Name = "Bid Review", Description = "Bid Review")]
	Bidreview,
	[XmlEnumSerialization("POCKETESTIMATE")]
	[Display(Name = "Pocket Estimate", Description = "Pocket Estimate")]
	PocketEstimate,
	[XmlEnumSerialization("FIELD")]
	[Display(Name = "Field", Description = "Field")]
	Field,
	[XmlEnumSerialization("DESK")]
	[Display(Name = "Desk", Description = "Desk")]
	Desk,
	[XmlEnumSerialization("SCTR")]
	[Display(Name = "Service Center", Description = "Service Center")]
	Sctr,
	[XmlEnumSerialization("SALVAGE")]
	[Display(Name = "Salvage", Description = "Salvage")]
	Salvage
}
