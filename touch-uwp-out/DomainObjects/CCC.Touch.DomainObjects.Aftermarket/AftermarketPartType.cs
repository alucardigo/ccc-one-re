using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Aftermarket;

public enum AftermarketPartType
{
	[DataMember(Name = "Aftermarket")]
	Aftermarket = 65,
	[DataMember(Name = "Reconditioned")]
	Reconditioned = 82,
	[DataMember(Name = "Optional OEM")]
	OptionalOEM = 79
}
