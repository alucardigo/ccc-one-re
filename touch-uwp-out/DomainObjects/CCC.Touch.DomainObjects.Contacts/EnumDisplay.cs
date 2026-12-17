using System;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Contacts;

public class EnumDisplay<T>
{
	public T Value { get; private set; }

	public string Display => ((Enum)(object)Value).GetDisplayName();

	public EnumDisplay(T enumValue)
	{
		if (enumValue is Enum)
		{
			Value = enumValue;
		}
	}
}
