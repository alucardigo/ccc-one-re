using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

public enum EstimateSequenceType
{
	[Display(Name = "None")]
	[XmlEnumSerialization("None")]
	None = 1,
	[Display(Name = "Front to Back")]
	[XmlEnumSerialization("FrontBack")]
	FrontToBack,
	[Display(Name = "Back to Front")]
	[XmlEnumSerialization("BackFront")]
	BackToFront
}
