using System;

namespace CCC.Touch.Framework.Patterns.IoC;

public class RegistrationTypeException : Exception
{
	private const string RegisterErrorText = "Cannot register type {0} - abstract classes or interfaces are not valid implementation types for {1}.";

	public RegistrationTypeException(Type type, string factory)
		: base(string.Format("Cannot register type {0} - abstract classes or interfaces are not valid implementation types for {1}.", new object[2] { type.FullName, factory }))
	{
	}

	public RegistrationTypeException(Type type, string factory, Exception innerException)
		: base(string.Format("Cannot register type {0} - abstract classes or interfaces are not valid implementation types for {1}.", new object[2] { type.FullName, factory }), innerException)
	{
	}
}
