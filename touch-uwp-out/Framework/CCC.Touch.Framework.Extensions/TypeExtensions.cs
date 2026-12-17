using System;
using System.Collections.Generic;
using System.Linq;
using System.Reflection;
using CCC.Touch.Framework.Collections;

namespace CCC.Touch.Framework.Extensions;

public static class TypeExtensions
{
	private sealed class GenericMethodCacheKey
	{
		private readonly Type[] _genericTypes;

		private readonly int _hashCode;

		private readonly string _methodName;

		private readonly Type[] _parameterTypes;

		private readonly Type _sourceType;

		public GenericMethodCacheKey(Type sourceType, string methodName, Type[] genericTypes, Type[] parameterTypes)
		{
			_sourceType = sourceType;
			_methodName = methodName;
			_genericTypes = genericTypes;
			_parameterTypes = parameterTypes;
			_hashCode = GenerateHashCode();
		}

		public override bool Equals(object obj)
		{
			if (!(obj is GenericMethodCacheKey genericMethodCacheKey))
			{
				return false;
			}
			if ((object)_sourceType != genericMethodCacheKey._sourceType)
			{
				return false;
			}
			if (!string.Equals(_methodName, genericMethodCacheKey._methodName, StringComparison.Ordinal))
			{
				return false;
			}
			if (_genericTypes.Length != genericMethodCacheKey._genericTypes.Length)
			{
				return false;
			}
			if (_parameterTypes.Length != genericMethodCacheKey._parameterTypes.Length)
			{
				return false;
			}
			for (int i = 0; i < _genericTypes.Length; i++)
			{
				if ((object)_genericTypes[i] != genericMethodCacheKey._genericTypes[i])
				{
					return false;
				}
			}
			for (int j = 0; j < _parameterTypes.Length; j++)
			{
				if ((object)_parameterTypes[j] != genericMethodCacheKey._parameterTypes[j])
				{
					return false;
				}
			}
			return true;
		}

		public override int GetHashCode()
		{
			return _hashCode;
		}

		private int GenerateHashCode()
		{
			int hashCode = _sourceType.GetHashCode();
			hashCode = (hashCode * 397) ^ _methodName.GetHashCode();
			for (int i = 0; i < _genericTypes.Length; i++)
			{
				hashCode = (hashCode * 397) ^ _genericTypes[i].GetHashCode();
			}
			for (int j = 0; j < _parameterTypes.Length; j++)
			{
				hashCode = (hashCode * 397) ^ _parameterTypes[j].GetHashCode();
			}
			return hashCode;
		}
	}

	public static readonly Type[] EmptyTypes;

	private static readonly SafeDictionary<GenericMethodCacheKey, MethodInfo> _genericMethodCache;

	static TypeExtensions()
	{
		EmptyTypes = new Type[0];
		_genericMethodCache = new SafeDictionary<GenericMethodCacheKey, MethodInfo>();
	}

	public static Assembly Assembly(this Type type)
	{
		return type.GetTypeInfo().Assembly;
	}

	public static Type BaseType(this Type type)
	{
		return type.GetTypeInfo().BaseType;
	}

	public static bool ContainsGenericParameters(this Type type)
	{
		return type.GetTypeInfo().ContainsGenericParameters;
	}

	public static MethodBase DeclaringMethod(this Type type)
	{
		return type.GetTypeInfo().DeclaringMethod;
	}

	public static IEnumerable<Type> FindInterfaces(this Type type, Func<Type, object, bool> filter, object criteria)
	{
		return (from walk in GetInterfaces(type)
			where filter(type, criteria)
			select walk).ToList().ToArray();
	}

	public static GenericParameterAttributes GenericParameterAttributes(this Type type)
	{
		return type.GetTypeInfo().GenericParameterAttributes;
	}

	public static ConstructorInfo GetConstructor(this Type type, Type[] types)
	{
		return type.GetConstructor(BindingFlags.Public, types);
	}

	public static ConstructorInfo GetConstructor(this Type type, BindingFlags flags, Type[] types)
	{
		flags |= BindingFlags.Instance | BindingFlags.Static;
		flags ^= BindingFlags.Static;
		return type.GetTypeInfo().DeclaredConstructors.FirstOrDefault((ConstructorInfo info) => info.CheckBindings(flags, inParent: false) && CheckParameters(info, types));
	}

	public static ConstructorInfo[] GetConstructors(this Type type, BindingFlags flags = BindingFlags.Instance | BindingFlags.Public)
	{
		return GetMembers<ConstructorInfo>(type, flags).ToArray();
	}

	public static ConstructorInfo GetDefaultConstructor(this Type type, BindingFlags flags = BindingFlags.Instance | BindingFlags.Public)
	{
		return GetMembers<ConstructorInfo>(type, flags).First((ConstructorInfo x) => x.GetParameters().Length == 0);
	}

	public static T GetCustomAttribute<T>(this Type type, bool inherit = false) where T : Attribute
	{
		return CustomAttributeExtensions.GetCustomAttribute<T>(type.GetTypeInfo(), inherit);
	}

	public static Attribute[] GetCustomAttributes(this Type type, bool inherit = false)
	{
		return CustomAttributeExtensions.GetCustomAttributes(type.GetTypeInfo(), inherit).ToArray();
	}

	public static Attribute[] GetCustomAttributes(this Type type, Type attributeType, bool inherit = false)
	{
		return CustomAttributeExtensions.GetCustomAttributes(type.GetTypeInfo(), attributeType, inherit).ToArray();
	}

	public static EventInfo GetEvent(this Type type, string name, BindingFlags flags = BindingFlags.Instance | BindingFlags.Static | BindingFlags.Public)
	{
		return GetMember<EventInfo>(type, name, flags);
	}

	public static EventInfo[] GetEvents(this Type type, BindingFlags flags = BindingFlags.Instance | BindingFlags.Public)
	{
		return GetMembers<EventInfo>(type, flags).ToArray();
	}

	public static FieldInfo GetField(this Type type, string name, BindingFlags flags = BindingFlags.Instance | BindingFlags.Static | BindingFlags.Public)
	{
		return GetMember<FieldInfo>(type, name, flags);
	}

	public static FieldInfo[] GetFields(this Type type, BindingFlags flags = BindingFlags.Instance | BindingFlags.Public)
	{
		return GetMembers<FieldInfo>(type, flags).ToArray();
	}

	public static Type[] GetGenericArguments(this Type type)
	{
		return type.GetTypeInfo().GenericTypeArguments;
	}

	public static MethodInfo GetGenericMethod(this Type sourceType, BindingFlags bindingFlags, string methodName, Type[] genericTypes, Type[] parameterTypes)
	{
		GenericMethodCacheKey key = new GenericMethodCacheKey(sourceType, methodName, genericTypes, parameterTypes);
		if (!_genericMethodCache.TryGetValue(key, out var value))
		{
			value = GetMethod(sourceType, bindingFlags, methodName, genericTypes, parameterTypes);
			_genericMethodCache[key] = value;
		}
		return value;
	}

	public static Type[] GetGenericParameterConstraints(this Type type)
	{
		return type.GetTypeInfo().GetGenericParameterConstraints();
	}

	public static Type GetInterface(this Type type, string name, bool ignoreCase = false)
	{
		TypeInfo typeInfo = type.GetTypeInfo();
		while (true)
		{
			foreach (Type @interface in GetInterfaces(type))
			{
				if (ignoreCase)
				{
					if (string.Compare(@interface.Name, name, StringComparison.CurrentCultureIgnoreCase) == 0)
					{
						return @interface;
					}
				}
				else if (@interface.FullName == name || @interface.Name == name)
				{
					return @interface;
				}
			}
			if ((object)typeInfo.BaseType == null)
			{
				break;
			}
			typeInfo = typeInfo.BaseType.GetTypeInfo();
		}
		return null;
	}

	public static InterfaceMapping GetInterfaceMap(this Type type, Type interfaceType)
	{
		return type.GetTypeInfo().GetRuntimeInterfaceMap(interfaceType);
	}

	public static IEnumerable<Type> GetInterfaces(this Type type)
	{
		return type.GetTypeInfo().ImplementedInterfaces.ToArray();
	}

	public static MethodInfo GetMethod(this Type type, string name, BindingFlags flags = BindingFlags.Instance | BindingFlags.Static | BindingFlags.Public)
	{
		return GetMember<MethodInfo>(type, name, flags);
	}

	public static MethodInfo GetMethod(this Type type, string name, BindingFlags flags, Type[] parameters)
	{
		return type.GetMethods(flags).FirstOrDefault((MethodInfo method) => method.Name == name && CheckParameters(method, parameters));
	}

	public static IEnumerable<MethodInfo> GetMethods(this Type type, BindingFlags flags = BindingFlags.Instance | BindingFlags.Public)
	{
		return GetMembers<MethodInfo>(type, flags).ToArray();
	}

	public static IEnumerable<PropertyInfo> GetProperties(this Type type, BindingFlags flags = BindingFlags.Instance | BindingFlags.Public)
	{
		return GetMembers<PropertyInfo>(type, flags).ToArray();
	}

	public static PropertyInfo GetProperty(this Type type, string name, BindingFlags flags = BindingFlags.Instance | BindingFlags.Static | BindingFlags.Public)
	{
		return GetMember<PropertyInfo>(type, name, flags);
	}

	public static TypeCode GetTypeCode(this Type type)
	{
		if ((object)type == null)
		{
			return TypeCode.Empty;
		}
		if (IsAssignableFrom(typeof(bool), type))
		{
			return TypeCode.Boolean;
		}
		if (IsAssignableFrom(typeof(char), type))
		{
			return TypeCode.Char;
		}
		if (IsAssignableFrom(typeof(sbyte), type))
		{
			return TypeCode.SByte;
		}
		if (IsAssignableFrom(typeof(byte), type))
		{
			return TypeCode.Byte;
		}
		if (IsAssignableFrom(typeof(short), type))
		{
			return TypeCode.Int16;
		}
		if (IsAssignableFrom(typeof(ushort), type))
		{
			return TypeCode.UInt16;
		}
		if (IsAssignableFrom(typeof(int), type))
		{
			return TypeCode.Int32;
		}
		if (IsAssignableFrom(typeof(uint), type))
		{
			return TypeCode.UInt32;
		}
		if (IsAssignableFrom(typeof(long), type))
		{
			return TypeCode.Int64;
		}
		if (IsAssignableFrom(typeof(ulong), type))
		{
			return TypeCode.UInt64;
		}
		if (IsAssignableFrom(typeof(float), type))
		{
			return TypeCode.Single;
		}
		if (IsAssignableFrom(typeof(double), type))
		{
			return TypeCode.Double;
		}
		if (IsAssignableFrom(typeof(decimal), type))
		{
			return TypeCode.Decimal;
		}
		if (IsAssignableFrom(typeof(DateTime), type))
		{
			return TypeCode.DateTime;
		}
		if (IsAssignableFrom(typeof(string), type))
		{
			return TypeCode.String;
		}
		return TypeCode.Object;
	}

	public static bool IsNullable(this Type type)
	{
		if (IsGenericType(type))
		{
			return (object)type.GetGenericTypeDefinition() == typeof(Nullable<>);
		}
		return false;
	}

	public static bool IsAbstract(this Type type)
	{
		return type.GetTypeInfo().IsAbstract;
	}

	public static bool IsArray(this Type type)
	{
		return type.GetTypeInfo().IsArray;
	}

	public static bool IsAssignableFrom(this Type type, Type toCheck)
	{
		return type.GetTypeInfo().IsAssignableFrom(toCheck.GetTypeInfo());
	}

	public static bool IsClass(this Type type)
	{
		return type.GetTypeInfo().IsClass;
	}

	public static bool IsEnum(this Type type)
	{
		return type.GetTypeInfo().IsEnum;
	}

	public static bool IsGenericType(this Type type)
	{
		return type.GetTypeInfo().IsGenericType;
	}

	public static bool IsGenericTypeDefinition(this Type type)
	{
		return type.GetTypeInfo().IsGenericTypeDefinition;
	}

	public static bool IsInterface(this Type type)
	{
		return type.GetTypeInfo().IsInterface;
	}

	public static bool IsNestedAssembly(this Type type)
	{
		return type.GetTypeInfo().IsNestedAssembly;
	}

	public static bool IsNestedFamORAssem(this Type type)
	{
		return type.GetTypeInfo().IsNestedFamORAssem;
	}

	public static bool IsNestedPublic(this Type type)
	{
		return type.GetTypeInfo().IsNestedPublic;
	}

	public static bool IsPrimitive(this Type type)
	{
		return type.GetTypeInfo().IsPrimitive;
	}

	public static bool IsPublic(this Type type)
	{
		return type.GetTypeInfo().IsPublic;
	}

	public static bool IsSealed(this Type type)
	{
		return type.GetTypeInfo().IsSealed;
	}

	public static bool IsSubclassOf(this Type type, Type toCheck)
	{
		return type.GetTypeInfo().IsSubclassOf(toCheck);
	}

	public static bool IsValueType(this Type type)
	{
		return type.GetTypeInfo().IsValueType;
	}

	public static bool IsVisible(this Type type)
	{
		return type.GetTypeInfo().IsVisible;
	}

	public static int MetadataToken(this Type type)
	{
		return type.GetHashCode();
	}

	public static Module Module(this Type type)
	{
		return ((MemberInfo)type.GetTypeInfo()).Module;
	}

	public static Type UnderlyingSystemType(this Type type)
	{
		return type;
	}

	private static bool CheckParameters(MethodBase method, Type[] parameters)
	{
		ParameterInfo[] methodParameters = method.GetParameters();
		if (methodParameters.Length == parameters.Length)
		{
			if (parameters.Length == 0)
			{
				return true;
			}
			return !parameters.Where((Type t, int index) => (object)t != methodParameters[index].ParameterType).Any();
		}
		return false;
	}

	private static T GetMember<T>(Type type, string name, BindingFlags flags) where T : MemberInfo
	{
		return GetMembers<T>(type, flags).FirstOrDefault((T member) => member.Name == name);
	}

	private static List<T> GetMembers<T>(Type type, BindingFlags flags) where T : MemberInfo
	{
		List<T> list = new List<T>();
		TypeInfo typeInfo = type.GetTypeInfo();
		bool flag = false;
		while (true)
		{
			bool parent = flag;
			list.AddRange(from T member in typeInfo.DeclaredMembers.Where((MemberInfo v) => v is T)
				where member.CheckBindings(flags, parent)
				select member);
			if ((object)typeof(T) == typeof(ConstructorInfo) || (object)typeInfo.BaseType == null)
			{
				break;
			}
			typeInfo = typeInfo.BaseType.GetTypeInfo();
			flag = true;
		}
		return list;
	}

	private static MethodInfo GetMethod(Type sourceType, BindingFlags flags, string methodName, Type[] genericTypes, Type[] parameterTypes)
	{
		List<MethodInfo> list = (from mi in sourceType.GetMethods(flags)
			where string.Equals(methodName, mi.Name, StringComparison.Ordinal)
			where mi.ContainsGenericParameters
			where mi.GetGenericArguments().Length == genericTypes.Length
			where mi.GetParameters().Length == parameterTypes.Length
			select mi.MakeGenericMethod(genericTypes) into mi
			where (from pi in mi.GetParameters()
				select pi.ParameterType).SequenceEqual(parameterTypes)
			select mi).ToList();
		if (list.Count > 1)
		{
			throw new AmbiguousMatchException();
		}
		return list.FirstOrDefault();
	}
}
