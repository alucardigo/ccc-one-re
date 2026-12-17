using System;
using CCC.Touch.DomainObjects.Workfile;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Extensions;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class RestrictedClaimTypesProfileComponent : IDefaultingProfileComponent<RestrictedClaimTypesProfileComponent>
{
	public RestrictedClaimTypeProfileElementCollection RestrictedClaimTypes { get; set; }

	public RestrictedClaimTypesProfileComponent()
	{
		RestrictedClaimTypes = new RestrictedClaimTypeProfileElementCollection();
	}

	public RestrictedClaimTypesProfileComponent SetDefaults()
	{
		if (RestrictedClaimTypes.Count == 0)
		{
			XmlEnumSerializationAttribute attribute = ClaimType.Vehicle.GetAttribute<XmlEnumSerializationAttribute>();
			RestrictedClaimTypes.Add(new RestrictedClaimTypeProfileElement
			{
				Code = attribute.XmlValue,
				Description = ClaimType.Vehicle.GetDisplayName()
			});
		}
		return this;
	}

	public static ClaimType? GetValue(string code)
	{
		foreach (object value in Enum.GetValues(typeof(ClaimType)))
		{
			XmlEnumSerializationAttribute attribute = ((Enum)value).GetAttribute<XmlEnumSerializationAttribute>();
			if (attribute == null)
			{
				throw new CCCException(string.Format("Unable to find XmlEnumAttribute on enum type {0}.  All {0} enum values must be attributed with XmlEnumAttribute in order to use this function.", new object[1] { typeof(ClaimType).FullName }));
			}
			if (code == attribute.XmlValue)
			{
				return (ClaimType)value;
			}
		}
		return null;
	}
}
