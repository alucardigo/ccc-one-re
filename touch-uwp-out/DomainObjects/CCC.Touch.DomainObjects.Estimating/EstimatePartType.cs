using System.ComponentModel.DataAnnotations;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

[DataContract(Name = "PARTTYPE")]
public enum EstimatePartType
{
	[DataMember(Name = "NONE")]
	[XmlEnumSerialization("NONE")]
	[Display(Name = "None", ShortName = "None")]
	None,
	[DataMember(Name = "OEM")]
	[XmlEnumSerialization("OEM")]
	[Display(Name = "OEM", ShortName = "OEM")]
	Oem,
	[DataMember(Name = "AM")]
	[XmlEnumSerialization("AM")]
	[Display(Name = "Aftermarket", ShortName = "A/M")]
	Aftermarket,
	[DataMember(Name = "RECYCLED")]
	[XmlEnumSerialization("RECYCLED")]
	[Display(Name = "Recycled", ShortName = "Recy")]
	Recycled,
	[DataMember(Name = "TIRE")]
	[XmlEnumSerialization("TIRE")]
	[Display(Name = "Tire", ShortName = "Tire")]
	Tire,
	[DataMember(Name = "RECONDITIONED")]
	[XmlEnumSerialization("RECONDITIONED")]
	[Display(Name = "Reconditioned", ShortName = "Recond")]
	Reconditioned,
	[DataMember(Name = "RECORED")]
	[XmlEnumSerialization("RECORED")]
	[Display(Name = "Recored", ShortName = "Recore")]
	Recored,
	[DataMember(Name = "GLASS")]
	[XmlEnumSerialization("GLASS")]
	[Display(Name = "Glass", ShortName = "Glass")]
	Glass,
	[DataMember(Name = "SUBLETPART")]
	[XmlEnumSerialization("SUBLETPART")]
	[Display(Name = "Sublet", ShortName = "Sublet")]
	Sublet,
	[DataMember(Name = "BLANK")]
	[XmlEnumSerialization("BLANK")]
	[Display(Name = "Blank", ShortName = "Blank")]
	Blank,
	[DataMember(Name = "OPTOEM")]
	[XmlEnumSerialization("OPTOEM")]
	[Display(Name = "Opt OEM", ShortName = "Opt OEM")]
	OptionalOem
}
