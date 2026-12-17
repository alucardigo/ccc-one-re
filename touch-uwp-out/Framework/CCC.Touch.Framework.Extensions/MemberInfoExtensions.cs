using System;
using System.Reflection;

namespace CCC.Touch.Framework.Extensions;

public static class MemberInfoExtensions
{
	public static bool CheckBindings(this MemberInfo member, BindingFlags flags, bool inParent)
	{
		if ((member.IsStatic() & ((flags & BindingFlags.Static) == BindingFlags.Static)) || (!member.IsStatic() & ((flags & BindingFlags.Instance) == BindingFlags.Instance)))
		{
			if (inParent && (flags & BindingFlags.FlattenHierarchy) == 0 && member.IsStatic())
			{
				return false;
			}
			if ((member.IsPublic() & ((flags & BindingFlags.Public) == BindingFlags.Public)) || (!member.IsPublic() & ((flags & BindingFlags.NonPublic) == BindingFlags.NonPublic)))
			{
				return true;
			}
			return false;
		}
		return false;
	}

	public static bool IsPublic(this MemberInfo member)
	{
		if (member is MethodBase methodBase)
		{
			return methodBase.IsPublic;
		}
		if (member is PropertyInfo propertyInfo)
		{
			if ((object)propertyInfo.GetMethod == null || !propertyInfo.GetMethod.IsPublic)
			{
				if ((object)propertyInfo.SetMethod != null)
				{
					return propertyInfo.SetMethod.IsPublic;
				}
				return false;
			}
			return true;
		}
		if (member is FieldInfo fieldInfo)
		{
			return fieldInfo.IsPublic;
		}
		if (member is EventInfo eventInfo)
		{
			if ((object)eventInfo.AddMethod == null || !eventInfo.AddMethod.IsPublic)
			{
				if ((object)eventInfo.RemoveMethod != null)
				{
					return eventInfo.RemoveMethod.IsPublic;
				}
				return false;
			}
			return true;
		}
		throw new NotSupportedException($"Cannot handle '{member.GetType()}'.");
	}

	public static bool IsStatic(this MemberInfo member)
	{
		if (member is MethodBase methodBase)
		{
			return methodBase.IsStatic;
		}
		if (member is PropertyInfo propertyInfo)
		{
			if ((object)propertyInfo.GetMethod == null || !propertyInfo.GetMethod.IsStatic)
			{
				if ((object)propertyInfo.SetMethod != null)
				{
					return propertyInfo.SetMethod.IsStatic;
				}
				return false;
			}
			return true;
		}
		if (member is FieldInfo fieldInfo)
		{
			return fieldInfo.IsStatic;
		}
		if (member is EventInfo eventInfo)
		{
			if ((object)eventInfo.AddMethod == null || !eventInfo.AddMethod.IsStatic)
			{
				if ((object)eventInfo.RemoveMethod != null)
				{
					return eventInfo.RemoveMethod.IsStatic;
				}
				return false;
			}
			return true;
		}
		throw new NotSupportedException($"Cannot handle '{member.GetType()}'.");
	}

	public static MemberTypes MemberType(this MemberInfo member)
	{
		if (member is MethodInfo)
		{
			return MethodInfoExtensions.MemberType();
		}
		throw new NotSupportedException($"Cannot handle '{member.GetType()}'.");
	}

	public static int MetadataToken(this MemberInfo member)
	{
		return member.GetHashCode();
	}
}
