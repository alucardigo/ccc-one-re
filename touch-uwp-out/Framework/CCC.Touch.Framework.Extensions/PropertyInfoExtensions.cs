using System;
using System.Reflection;

namespace CCC.Touch.Framework.Extensions;

public static class PropertyInfoExtensions
{
	public static MethodInfo GetGetMethod(this PropertyInfo prop, bool nonPublic = false)
	{
		if ((object)prop.GetMethod != null && (prop.GetMethod.IsPublic | nonPublic))
		{
			return prop.GetMethod;
		}
		return null;
	}

	public static MethodInfo GetSetMethod(this PropertyInfo prop, bool nonPublic = false)
	{
		if ((object)prop.SetMethod != null && (prop.SetMethod.IsPublic | nonPublic))
		{
			return prop.SetMethod;
		}
		return null;
	}

	public static Type ReflectedType(this PropertyInfo prop)
	{
		return prop.DeclaringType;
	}
}
