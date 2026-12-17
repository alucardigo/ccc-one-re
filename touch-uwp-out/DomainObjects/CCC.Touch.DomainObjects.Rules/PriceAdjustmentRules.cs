namespace CCC.Touch.DomainObjects.Rules;

public sealed class PriceAdjustmentRules
{
	public bool BettermentAllowed
	{
		get
		{
			if (!BettermentForPrice && !BettermentForLabor)
			{
				return BettermentForRefinish;
			}
			return true;
		}
	}

	public bool BettermentForPrice { get; set; }

	public bool BettermentForLabor { get; set; }

	public bool BettermentForRefinish { get; set; }

	public PriceAdjustmentRules()
	{
		BettermentForPrice = true;
		BettermentForLabor = true;
		BettermentForRefinish = true;
	}

	public PriceAdjustmentRules Clone()
	{
		return (PriceAdjustmentRules)MemberwiseClone();
	}
}
