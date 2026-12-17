using System.Collections.Generic;
using System.Linq;
using System.Reflection;

namespace CCC.Touch.Framework.Extensions;

public static class MethodInfoExtensions
{
	public static MethodInfo GetBaseDefinition(this MethodInfo method)
	{
		BindingFlags bindingFlags = BindingFlags.Instance;
		bindingFlags = ((!method.IsPublic) ? (bindingFlags | BindingFlags.NonPublic) : (bindingFlags | BindingFlags.Public));
		TypeInfo typeInfo = method.DeclaringType.GetTypeInfo();
		List<MethodInfo> list = new List<MethodInfo>();
		while (true)
		{
			MethodInfo method2 = typeInfo.AsType().GetMethod(method.Name, bindingFlags, (from parameter in method.GetParameters()
				select parameter.ParameterType).ToArray());
			if ((object)method2 != null)
			{
				list.Add(method2);
			}
			if ((object)typeInfo.BaseType == null)
			{
				break;
			}
			typeInfo = typeInfo.BaseType.GetTypeInfo();
		}
		return list.Last();
	}

	public static bool IsAbstract(this MethodBase method)
	{
		return method.IsAbstract;
	}

	public static MemberTypes MemberType()
	{
		return MemberTypes.Method;
	}
}
