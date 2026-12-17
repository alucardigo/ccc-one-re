using System.Collections.Generic;

public static class DictionaryExtensions
{
	public static bool TryGetValueAndCast<TKey, TValue, TValueAs>(this Dictionary<TKey, TValue> dictionary, TKey key, out TValueAs value) where TValueAs : TValue
	{
		bool result = dictionary.TryGetValue(key, out var value2);
		value = (TValueAs)(object)value2;
		return result;
	}
}
