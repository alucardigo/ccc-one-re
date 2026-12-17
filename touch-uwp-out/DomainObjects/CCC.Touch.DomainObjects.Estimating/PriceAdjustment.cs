namespace CCC.Touch.DomainObjects.Estimating;

public class PriceAdjustment
{
	public decimal Percentage { get; set; }

	public PriceAdjustmentType AdjustmentType { get; set; }

	public BettermentMethodType MethodType { get; set; }

	public PriceAdjustment()
	{
		AdjustmentType = PriceAdjustmentType.None;
	}
}
