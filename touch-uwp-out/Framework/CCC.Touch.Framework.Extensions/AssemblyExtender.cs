using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Reflection;

namespace CCC.Touch.Framework.Extensions;

public static class AssemblyExtender
{
	public static Type[] GetTypes(this Assembly asm)
	{
		return asm.DefinedTypes.Select((TypeInfo type) => type.AsType()).ToArray();
	}

	public static IEnumerable<Type> SafeGetTypes(this Assembly assembly)
	{
		try
		{
			return GetTypes(assembly);
		}
		catch (FileNotFoundException)
		{
			return new Type[0];
		}
		catch (NotSupportedException)
		{
			return new Type[0];
		}
	}
}
