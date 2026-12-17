using CCC.Touch.Framework;

namespace CCC.Touch.DomainObjects.Rates.Extensions;

public static class ChargeCategoryTypeExtensions
{
	public static string ToAbbreviation(this ChargeCategorySubType chargeCategorySubType)
	{
		return chargeCategorySubType switch
		{
			ChargeCategorySubType.MiscUser1 => "1", 
			ChargeCategorySubType.MiscUser2 => "2", 
			ChargeCategorySubType.MiscUser3 => "3", 
			ChargeCategorySubType.MiscUser4 => "4", 
			ChargeCategorySubType.LbrUser1 => "1", 
			ChargeCategorySubType.LbrUser2 => "2", 
			ChargeCategorySubType.LbrUser3 => "3", 
			ChargeCategorySubType.LbrUser4 => "4", 
			_ => throw new CCCEnumSwitchException(chargeCategorySubType), 
		};
	}
}
