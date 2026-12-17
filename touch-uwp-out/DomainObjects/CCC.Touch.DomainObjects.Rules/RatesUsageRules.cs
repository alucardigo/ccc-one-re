namespace CCC.Touch.DomainObjects.Rules;

public sealed class RatesUsageRules
{
	public bool AllowAftermarketDiscount { get; set; }

	public bool AllowTieredTax { get; set; }

	public bool AllowUserDefinedRate { get; set; }

	public RatesUsageRules()
	{
		AllowAftermarketDiscount = true;
		AllowTieredTax = true;
		AllowUserDefinedRate = true;
	}

	public RatesUsageRules Clone()
	{
		return (RatesUsageRules)MemberwiseClone();
	}
}
