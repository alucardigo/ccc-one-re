using System;

namespace CCC.Touch.Framework.Patterns.IoC;

public class ResolutionException : Exception
{
	private const string ErrorText = "Unable to resolve type: {0}";

	public ResolutionException(Type type)
		: base($"Unable to resolve type: {type.FullName}")
	{
	}

	public ResolutionException(Type type, Exception innerException)
		: base($"Unable to resolve type: {type.FullName}", innerException)
	{
	}
}
