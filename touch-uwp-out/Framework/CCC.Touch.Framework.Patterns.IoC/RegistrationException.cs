using System;

namespace CCC.Touch.Framework.Patterns.IoC;

public class RegistrationException : Exception
{
	private const string CONVERT_ERROR_TEXT = "Cannot convert current registration of {0} to {1}";

	private const string GENERIC_CONSTRAINT_ERROR_TEXT = "Type {1} is not valid for a registration of type {0}";

	public RegistrationException(Type type, string method)
		: base(string.Format("Cannot convert current registration of {0} to {1}", new object[2] { type.FullName, method }))
	{
	}

	public RegistrationException(Type type, string method, Exception innerException)
		: base(string.Format("Cannot convert current registration of {0} to {1}", new object[2] { type.FullName, method }), innerException)
	{
	}

	public RegistrationException(Type registerType, Type implementationType)
		: base(string.Format("Type {1} is not valid for a registration of type {0}", new object[2] { registerType.FullName, implementationType.FullName }))
	{
	}

	public RegistrationException(Type registerType, Type implementationType, Exception innerException)
		: base(string.Format("Type {1} is not valid for a registration of type {0}", new object[2] { registerType.FullName, implementationType.FullName }), innerException)
	{
	}
}
