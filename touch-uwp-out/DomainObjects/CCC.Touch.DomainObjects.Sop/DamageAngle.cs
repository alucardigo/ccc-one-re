using System.ComponentModel.DataAnnotations;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Sop;

[DataContract]
public enum DamageAngle
{
	[EnumMember(Value = "U")]
	Unknown,
	[EnumMember(Value = "F")]
	[Display(Order = 0)]
	Front,
	[EnumMember(Value = "L")]
	[Display(Order = 1)]
	Left,
	[EnumMember(Value = "R")]
	[Display(Order = 2)]
	Right,
	[EnumMember(Value = "B")]
	[Display(Order = 3)]
	Back,
	[EnumMember(Value = "T")]
	[Display(Order = 4)]
	Top
}
