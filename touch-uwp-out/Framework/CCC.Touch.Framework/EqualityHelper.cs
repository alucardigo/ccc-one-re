using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework;

public static class EqualityHelper
{
	public static bool IsEqual<T>(T oldValue, T newValue)
	{
		if (oldValue == null && newValue == null)
		{
			return true;
		}
		if (oldValue == null || newValue == null)
		{
			return false;
		}
		if (TypeExtensions.IsValueType(typeof(T)))
		{
			return oldValue.Equals(newValue);
		}
		return object.Equals(oldValue, newValue);
	}
}
