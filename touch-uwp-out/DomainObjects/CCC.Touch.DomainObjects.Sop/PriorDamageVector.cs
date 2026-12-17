using System.Runtime.Serialization;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Sop;

[DataContract]
public class PriorDamageVector
{
	[IgnoreDataMember]
	public DamageType Type
	{
		get
		{
			if (!EnumUtility.TryParseFromEnumMemberValue<DamageType>(TypeCode, out var result))
			{
				return DamageType.Unknown;
			}
			return result;
		}
	}

	[IgnoreDataMember]
	public DamageAngle Angle
	{
		get
		{
			if (!EnumUtility.TryParseFromEnumMemberValue<DamageAngle>(AngleCode, out var result))
			{
				return DamageAngle.Unknown;
			}
			return result;
		}
	}

	[DataMember(Name = "a")]
	public string AngleCode { get; set; }

	[DataMember(Name = "t")]
	public string TypeCode { get; set; }

	[DataMember(Name = "x")]
	public float X { get; set; }

	[DataMember(Name = "y")]
	public float Y { get; set; }
}
