using CCC.Touch.DomainObjects.Shopping;
using CCC.Touch.Framework;

namespace CCC.Touch.DomainObjects.Aftermarket;

public static class AftermarketPartTypeExtensions
{
	public static ShoppingPartType ToShoppingPartType(this AftermarketPartType type)
	{
		return type switch
		{
			AftermarketPartType.Aftermarket => ShoppingPartType.Aftermarket, 
			AftermarketPartType.OptionalOEM => ShoppingPartType.OptionalOEM, 
			AftermarketPartType.Reconditioned => ShoppingPartType.Reconditioned, 
			_ => throw new CCCEnumSwitchException(type), 
		};
	}
}
