using System;
using System.Collections.Generic;
using System.Linq;
using System.Reflection;
using CCC.Touch.Framework.Extensions;
using Newtonsoft.Json;
using Newtonsoft.Json.Serialization;

namespace CCC.Touch.Framework.Serialization;

public sealed class TouchContractResolver : DefaultContractResolver
{
	private readonly short _serializationVersion;

	public TouchContractResolver(short serializationVersion)
		: base(shareCache: false)
	{
		_serializationVersion = serializationVersion;
	}

	protected override JsonProperty CreateProperty(MemberInfo member, MemberSerialization memberSerialization)
	{
		JsonProperty jsonProperty = base.CreateProperty(member, memberSerialization);
		List<CustomAttributeData> list = member.CustomAttributes.ToList();
		if (list.Count > 0)
		{
			short? introducedVersion = null;
			short? deprecatedVersion = null;
			CustomAttributeData customAttributeData = list.FirstOrDefault((CustomAttributeData x) => (object)x.AttributeType == typeof(IntroducedSerializationAttribute));
			if (customAttributeData != null)
			{
				introducedVersion = (short)customAttributeData.ConstructorArguments.Single().Value;
			}
			CustomAttributeData customAttributeData2 = list.FirstOrDefault((CustomAttributeData x) => (object)x.AttributeType == typeof(DeprecatedSerializationAttribute));
			if (customAttributeData2 != null)
			{
				deprecatedVersion = (short)customAttributeData2.ConstructorArguments.Single().Value;
			}
			if (introducedVersion.HasValue && deprecatedVersion.HasValue)
			{
				jsonProperty.ShouldSerialize = (object x) => introducedVersion.Value <= _serializationVersion && deprecatedVersion.Value > _serializationVersion;
			}
			else if (introducedVersion.HasValue)
			{
				jsonProperty.ShouldSerialize = (object x) => introducedVersion.Value <= _serializationVersion;
			}
			else if (deprecatedVersion.HasValue)
			{
				jsonProperty.ShouldSerialize = (object x) => deprecatedVersion.Value > _serializationVersion;
			}
		}
		if (list.Count > 0)
		{
			CustomAttributeData customAttributeData3 = list.FirstOrDefault((CustomAttributeData x) => (object)x.AttributeType == typeof(CustomSerializerAttribute));
			if (customAttributeData3 != null)
			{
				object obj = ((Type)customAttributeData3.ConstructorArguments.Single().Value).GetDefaultConstructor().Invoke(new object[0]);
				jsonProperty.Converter = ((ICustomSerializer)obj).CustomConverter;
			}
		}
		return jsonProperty;
	}
}
