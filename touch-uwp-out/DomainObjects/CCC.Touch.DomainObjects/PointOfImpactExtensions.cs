using System;
using System.Collections.Generic;
using System.Linq;
using System.Reflection;
using CCC.Touch.DomainObjects.Attachments;
using CCC.Touch.DomainObjects.Options;
using CCC.Touch.DomainObjects.Vehicle;
using CCC.Touch.DomainObjects.Vehicles;
using CCC.Touch.DomainObjects.Vehicles.Attributes;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects;

public static class PointOfImpactExtensions
{
	public static bool IsForVehicleType(this PointOfImpact e, string vehicleType)
	{
		if (vehicleType == "MC")
		{
			return e.GetAttribute<VehiclePointOfImpactAttribute>() == null;
		}
		return e.GetAttribute<VehiclePointOfImpactAttribute>() != null;
	}

	public static string GetDescription(this PointOfImpact? pointOfImpact)
	{
		if (!pointOfImpact.HasValue)
		{
			return null;
		}
		return pointOfImpact.GetAttribute<PointOfImpactDescriptionAttribute>().Name;
	}

	public static string GetDescription(this PointOfImpact pointOfImpact)
	{
		PointOfImpactDescriptionAttribute attribute = pointOfImpact.GetAttribute<PointOfImpactDescriptionAttribute>();
		if (attribute == null)
		{
			return string.Empty;
		}
		return attribute.Name;
	}

	public static T GetAttribute<T>(this Enum value) where T : Attribute
	{
		return (T)CustomAttributeExtensions.GetCustomAttributes(TypeExtensions.GetField(value.GetType(), value.ToString()), typeof(T), inherit: false).SingleOrDefault();
	}

	public static string GetDescription(this PointOfImpact? pointOfImpact, ImpactCodeType impactCodeType, List<ImpactCode> impactCodes)
	{
		if (!pointOfImpact.HasValue)
		{
			return null;
		}
		int pointOfImpactCode = pointOfImpact.ToImpactCode(impactCodeType);
		ImpactCode impactCode = impactCodes.FirstOrDefault((ImpactCode x) => short.TryParse(x.CiecaCode, out var result) && result == pointOfImpactCode);
		string description = pointOfImpact.GetDescription();
		if (impactCode != null)
		{
			description = impactCode.Description;
		}
		if (description.Length > 3)
		{
			return description.Substring(3);
		}
		return string.Empty;
	}

	public static int ToImpactCode(this PointOfImpact? pointOfImpact, ImpactCodeType impactCodeType)
	{
		if (!pointOfImpact.HasValue)
		{
			throw new Exception("Do not convert null values to a code.");
		}
		switch (pointOfImpact.Value)
		{
		case PointOfImpact.POI25:
		case PointOfImpact.POI26:
		case PointOfImpact.POI27:
		case PointOfImpact.POI28:
			impactCodeType = ImpactCodeType.CIECA;
			break;
		case PointOfImpact.POI29:
		case PointOfImpact.POI30:
		case PointOfImpact.POI32:
		case PointOfImpact.POIHail:
		case PointOfImpact.POIGlass:
			impactCodeType = ImpactCodeType.CE;
			break;
		}
		if (impactCodeType != ImpactCodeType.CIECA)
		{
			return pointOfImpact.ToPathwaysImpactCode();
		}
		return pointOfImpact.ToCeicaImpactCode();
	}

	public static AttachmentClassification? ToAttachmentClassicaition(this PointOfImpact? value)
	{
		if (!value.HasValue)
		{
			return null;
		}
		return value switch
		{
			PointOfImpact.POI1 => (AttachmentClassification?)AttachmentClassification.RightFront, 
			PointOfImpact.POI2 => AttachmentClassification.RightFender, 
			PointOfImpact.POI3 => AttachmentClassification.RightTbone, 
			PointOfImpact.POI4 => AttachmentClassification.RightQuarterPanel, 
			PointOfImpact.POI5 => AttachmentClassification.RightRear, 
			PointOfImpact.POI6 => AttachmentClassification.Rear, 
			PointOfImpact.POI7 => AttachmentClassification.LeftRear, 
			PointOfImpact.POI8 => AttachmentClassification.LeftQuarterPanel, 
			PointOfImpact.POI9 => AttachmentClassification.LeftTbone, 
			PointOfImpact.POI10 => AttachmentClassification.LeftFender, 
			PointOfImpact.POI11 => AttachmentClassification.LeftFront, 
			PointOfImpact.POI12 => AttachmentClassification.Front, 
			PointOfImpact.POI13 => AttachmentClassification.Rollover, 
			_ => null, 
		};
	}

	public static PointOfImpact ToPathwaysPointOfImpact(this int value)
	{
		return value switch
		{
			1 => PointOfImpact.POI1, 
			2 => PointOfImpact.POI2, 
			3 => PointOfImpact.POI3, 
			4 => PointOfImpact.POI4, 
			5 => PointOfImpact.POI5, 
			6 => PointOfImpact.POI6, 
			7 => PointOfImpact.POI7, 
			8 => PointOfImpact.POI8, 
			9 => PointOfImpact.POI9, 
			10 => PointOfImpact.POI10, 
			11 => PointOfImpact.POI11, 
			12 => PointOfImpact.POI12, 
			13 => PointOfImpact.POI13, 
			14 => PointOfImpact.POI14, 
			15 => PointOfImpact.POI15, 
			16 => PointOfImpact.POI16, 
			17 => PointOfImpact.POI17, 
			18 => PointOfImpact.POI18, 
			19 => PointOfImpact.POI19, 
			20 => PointOfImpact.POI20, 
			21 => PointOfImpact.POI21, 
			22 => PointOfImpact.POI22, 
			23 => PointOfImpact.POI23, 
			24 => PointOfImpact.POI24, 
			25 => PointOfImpact.POI25, 
			26 => PointOfImpact.POI26, 
			27 => PointOfImpact.POI27, 
			28 => PointOfImpact.POI28, 
			29 => PointOfImpact.POI29, 
			30 => PointOfImpact.POI30, 
			31 => PointOfImpact.POI31, 
			32 => PointOfImpact.POIGlass, 
			_ => throw new CCCEnumSwitchException(value.ToString()), 
		};
	}

	public static int ToPathwaysImpactCode(this PointOfImpact? value)
	{
		return value switch
		{
			PointOfImpact.POI1 => 1, 
			PointOfImpact.POI2 => 2, 
			PointOfImpact.POI3 => 3, 
			PointOfImpact.POI4 => 4, 
			PointOfImpact.POI5 => 5, 
			PointOfImpact.POI6 => 6, 
			PointOfImpact.POI7 => 7, 
			PointOfImpact.POI8 => 8, 
			PointOfImpact.POI9 => 9, 
			PointOfImpact.POI10 => 10, 
			PointOfImpact.POI11 => 11, 
			PointOfImpact.POI12 => 12, 
			PointOfImpact.POI13 => 13, 
			PointOfImpact.POI14 => 14, 
			PointOfImpact.POI15 => 15, 
			PointOfImpact.POI16 => 16, 
			PointOfImpact.POI17 => 17, 
			PointOfImpact.POI18 => 18, 
			PointOfImpact.POI19 => 19, 
			PointOfImpact.POI20 => 20, 
			PointOfImpact.POI21 => 21, 
			PointOfImpact.POI22 => 22, 
			PointOfImpact.POI23 => 23, 
			PointOfImpact.POI24 => 24, 
			PointOfImpact.POI25 => 25, 
			PointOfImpact.POI26 => 26, 
			PointOfImpact.POI27 => 27, 
			PointOfImpact.POI28 => 28, 
			PointOfImpact.POI29 => 29, 
			PointOfImpact.POI30 => 30, 
			PointOfImpact.POI31 => 31, 
			PointOfImpact.POIGlass => 32, 
			_ => throw new CCCEnumSwitchException(value.ToString()), 
		};
	}

	public static PointOfImpact ToCeicaPointOfImpact(this int value)
	{
		return value switch
		{
			0 => PointOfImpact.POI0, 
			1 => PointOfImpact.POI1, 
			2 => PointOfImpact.POI2, 
			3 => PointOfImpact.POI3, 
			4 => PointOfImpact.POI4, 
			5 => PointOfImpact.POI5, 
			6 => PointOfImpact.POI6, 
			7 => PointOfImpact.POI7, 
			8 => PointOfImpact.POI8, 
			9 => PointOfImpact.POI9, 
			10 => PointOfImpact.POI10, 
			11 => PointOfImpact.POI11, 
			12 => PointOfImpact.POI12, 
			13 => PointOfImpact.POI13, 
			14 => PointOfImpact.POI14, 
			15 => PointOfImpact.POI15, 
			16 => PointOfImpact.POI16, 
			17 => PointOfImpact.POI17, 
			18 => PointOfImpact.POI18, 
			19 => PointOfImpact.POI19, 
			20 => PointOfImpact.POI20, 
			21 => PointOfImpact.POI21, 
			22 => PointOfImpact.POI22, 
			23 => PointOfImpact.POI23, 
			24 => PointOfImpact.POI24, 
			25 => PointOfImpact.POI25, 
			26 => PointOfImpact.POI26, 
			27 => PointOfImpact.POI27, 
			28 => PointOfImpact.POI28, 
			29 => PointOfImpact.POI29, 
			30 => PointOfImpact.POI30, 
			31 => PointOfImpact.POI31, 
			_ => throw new CCCEnumSwitchException(value.ToString()), 
		};
	}

	public static int ToCeicaImpactCode(this PointOfImpact? value)
	{
		return value switch
		{
			PointOfImpact.POI0 => 0, 
			PointOfImpact.POI1 => 1, 
			PointOfImpact.POI2 => 2, 
			PointOfImpact.POI3 => 3, 
			PointOfImpact.POI4 => 4, 
			PointOfImpact.POI5 => 5, 
			PointOfImpact.POI6 => 6, 
			PointOfImpact.POI7 => 7, 
			PointOfImpact.POI8 => 8, 
			PointOfImpact.POI9 => 9, 
			PointOfImpact.POI10 => 10, 
			PointOfImpact.POI11 => 11, 
			PointOfImpact.POI12 => 12, 
			PointOfImpact.POI13 => 13, 
			PointOfImpact.POI14 => 14, 
			PointOfImpact.POI15 => 15, 
			PointOfImpact.POI16 => 16, 
			PointOfImpact.POI17 => 17, 
			PointOfImpact.POI18 => 18, 
			PointOfImpact.POI19 => 19, 
			PointOfImpact.POI20 => 20, 
			PointOfImpact.POI21 => 21, 
			PointOfImpact.POI22 => 22, 
			PointOfImpact.POI23 => 23, 
			PointOfImpact.POI24 => 24, 
			PointOfImpact.POI25 => 25, 
			PointOfImpact.POI26 => 26, 
			PointOfImpact.POI27 => 27, 
			PointOfImpact.POI28 => 28, 
			PointOfImpact.POI29 => 29, 
			PointOfImpact.POI30 => 30, 
			PointOfImpact.POI31 => 31, 
			_ => throw new CCCEnumSwitchException(value.ToString()), 
		};
	}
}
