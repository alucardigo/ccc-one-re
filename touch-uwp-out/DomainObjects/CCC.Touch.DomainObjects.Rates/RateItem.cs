namespace CCC.Touch.DomainObjects.Rates;

public class RateItem
{
	public int EffectiveStage { get; set; }

	public int OriginalStage { get; set; }

	public decimal ActualRate { get; set; }

	public decimal Surcharge { get; set; }

	public bool IsByPercentage { get; set; }

	public TaxTierCollection Tiers { get; set; }

	public RateItem()
	{
		Tiers = new TaxTierCollection();
	}
}
