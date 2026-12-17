namespace CCC.Touch.DomainObjects.Estimating;

public class EstimateCalculationPrintImage
{
	public decimal TotalSupplementAmount { get; set; }

	public decimal NetSupplementCost { get; set; }

	public decimal SupplementAdjustment { get; set; }

	public EstimateCalulationPrintSupplementCollection Supplements { get; set; }

	public EstimateCalculationPrintImage()
	{
		Supplements = new EstimateCalulationPrintSupplementCollection();
	}

	public EstimateCalculationPrintImage Clone()
	{
		return (EstimateCalculationPrintImage)MemberwiseClone();
	}
}
