using System.ComponentModel.DataAnnotations;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Sop;

[DataContract]
public enum DamageType
{
	[EnumMember(Value = "U")]
	[Display(Name = "Unknown")]
	Unknown,
	[EnumMember(Value = "S")]
	[Display(Name = "Scratch", Order = 0)]
	Scratch,
	[EnumMember(Value = "D")]
	[Display(Name = "Dent/Ding", Order = 2)]
	Dent,
	[EnumMember(Value = "C")]
	[Display(Name = "Chip", Order = 1)]
	Chip,
	[EnumMember(Value = "L")]
	[Display(Name = "Loose Molding", Order = 3)]
	LooseMoulding,
	[EnumMember(Value = "B")]
	[Display(Name = "Broken/Cracked", Order = 4)]
	Broken,
	[EnumMember(Value = "R")]
	[Display(Name = "Rust", Order = 5)]
	Rust,
	[EnumMember(Value = "M")]
	[Display(Name = "Missing Part", Order = 6)]
	MissingPart,
	[EnumMember(Value = "F")]
	[Display(Name = "Sun Fade", Order = 7)]
	SunFade
}
