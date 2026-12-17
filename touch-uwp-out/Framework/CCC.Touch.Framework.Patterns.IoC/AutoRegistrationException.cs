using System;
using System.Collections.Generic;
using System.Linq;

namespace CCC.Touch.Framework.Patterns.IoC;

public class AutoRegistrationException : Exception
{
	private const string ErrorText = "Duplicate implementation of type {0} found ({1}).";

	private static string getTypesString(IEnumerable<Type> types)
	{
		IEnumerable<string> source = types.Select((Type type) => type.FullName);
		return string.Join(",", source.ToArray());
	}

	public AutoRegistrationException(Type registerType, IEnumerable<Type> types)
		: base(string.Format("Duplicate implementation of type {0} found ({1}).", new object[2]
		{
			registerType,
			getTypesString(types)
		}))
	{
	}

	public AutoRegistrationException(Type registerType, IEnumerable<Type> types, Exception innerException)
		: base(string.Format("Duplicate implementation of type {0} found ({1}).", new object[2]
		{
			registerType,
			getTypesString(types)
		}), innerException)
	{
	}
}
