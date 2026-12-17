using System;

namespace CCC.Touch.Framework.Patterns.IoC;

public class WeakReferenceException : Exception
{
	private const string ErrorText = "Unable to instantiate {0} - referenced object has been reclaimed";

	public WeakReferenceException(Type type)
		: base($"Unable to instantiate {type.FullName} - referenced object has been reclaimed")
	{
	}

	public WeakReferenceException(Type type, Exception innerException)
		: base($"Unable to instantiate {type.FullName} - referenced object has been reclaimed", innerException)
	{
	}
}
