namespace CCC.Touch.DomainObjects.Quote;

public static class VendorQuoteDamageCodeParser
{
	public static decimal? ParseDamageUnits(this string damageCode)
	{
		if (string.IsNullOrEmpty(damageCode) || damageCode.Length < 3)
		{
			return null;
		}
		if (!decimal.TryParse(damageCode.SafeSubstring(2, damageCode.Length - 2), out var result))
		{
			return null;
		}
		return result;
	}

	public static string ParseDamageType(this string damageCode)
	{
		if (string.IsNullOrEmpty(damageCode) || damageCode.Length < 3)
		{
			return string.Empty;
		}
		return $"{damageCode[1]}";
	}

	public static string ParseDamageLocation(this string damageCode)
	{
		if (string.IsNullOrEmpty(damageCode) || damageCode.Length < 3)
		{
			return string.Empty;
		}
		return $"{damageCode[0]}";
	}
}
