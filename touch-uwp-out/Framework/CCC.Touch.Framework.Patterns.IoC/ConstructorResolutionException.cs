using System;

namespace CCC.Touch.Framework.Patterns.IoC;

public class ConstructorResolutionException : Exception
{
	private const string ErrorText = "Unable to resolve constructor for {0} using provided Expression.";

	public ConstructorResolutionException(Type type)
		: base($"Unable to resolve constructor for {type.FullName} using provided Expression.")
	{
	}

	public ConstructorResolutionException(Type type, Exception innerException)
		: base($"Unable to resolve constructor for {type.FullName} using provided Expression.", innerException)
	{
	}

	public ConstructorResolutionException(string message, Exception innerException)
		: base(message, innerException)
	{
	}

	public ConstructorResolutionException(string message)
		: base(message)
	{
	}
}
