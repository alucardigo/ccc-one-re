namespace CCC.Touch.DomainObjects.Estimating.Totals;

public class EstimateChargeCategoryStageTotal
{
	public EstimateType OriginalStage { get; set; }

	public decimal Amount { get; set; }

	public decimal Hours { get; set; }

	public EstimateChargeCategoryStageTotal()
	{
		OriginalStage = EstimateType.NoEstimate;
		Hours = 0.00m;
		Amount = 0.00m;
	}

	public static EstimateChargeCategoryStageTotal operator -(EstimateChargeCategoryStageTotal stage1Total, EstimateChargeCategoryStageTotal stage2Total)
	{
		return new EstimateChargeCategoryStageTotal
		{
			OriginalStage = stage1Total.OriginalStage,
			Amount = stage1Total.Amount - stage2Total.Amount,
			Hours = stage1Total.Hours - stage2Total.Hours
		};
	}
}
