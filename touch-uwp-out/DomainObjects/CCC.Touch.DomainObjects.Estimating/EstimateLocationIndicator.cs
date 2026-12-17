using System.ComponentModel.DataAnnotations;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

[DataContract(Name = "LOCINDICATOR")]
public enum EstimateLocationIndicator
{
	[Display(Name = "")]
	[DataMember(Name = "NOLOCINDICATOR")]
	[XmlEnumSerialization("NOLOCINDICATOR")]
	None,
	[Display(Name = "RT")]
	[DataMember(Name = "RIGHT")]
	[XmlEnumSerialization("RIGHT")]
	Right,
	[Display(Name = "LT")]
	[DataMember(Name = "LEFT")]
	[XmlEnumSerialization("LEFT")]
	Left,
	[Display(Name = "LT/Front")]
	[DataMember(Name = "LEFTFRONT")]
	[XmlEnumSerialization("LEFTFRONT")]
	LeftFront,
	[Display(Name = "RT/Front")]
	[DataMember(Name = "RIGHTFRONT")]
	[XmlEnumSerialization("RIGHTFRONT")]
	RightFront,
	[Display(Name = "LT/Rear")]
	[DataMember(Name = "LEFTREAR")]
	[XmlEnumSerialization("LEFTREAR")]
	LeftRear,
	[Display(Name = "RT/Rear")]
	[DataMember(Name = "RIGHTREAR")]
	[XmlEnumSerialization("RIGHTREAR")]
	RightRear,
	[Display(Name = "Spare")]
	[DataMember(Name = "SPARE")]
	[XmlEnumSerialization("SPARE")]
	Spare
}
