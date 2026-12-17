using System.Runtime.Serialization;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

[DataContract(Name = "LOCATIONTYPE")]
public enum EstimateLocationType
{
	[DataMember(Name = "NOLOCATIONTYPE")]
	[XmlEnumSerialization("NOLOCATIONTYPE")]
	None,
	[DataMember(Name = "LEFTRIGHT")]
	[XmlEnumSerialization("LEFTRIGHT")]
	LeftRight,
	[DataMember(Name = "LRFR")]
	[XmlEnumSerialization("LRFR")]
	LeftRightFrontRear
}
