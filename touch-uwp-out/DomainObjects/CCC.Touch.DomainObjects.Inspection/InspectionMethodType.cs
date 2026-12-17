using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Inspection;

public enum InspectionMethodType
{
	[XmlEnumSerialization("PHYSI")]
	[Display(Name = "Physical", Description = "Physical")]
	Physical,
	[XmlEnumSerialization("PHOTO")]
	[Display(Name = "Photo", Description = "Photo")]
	Photo,
	[XmlEnumSerialization("VIDEO")]
	[Display(Name = "Video", Description = "Video")]
	Video
}
