using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.Estimating.Totals;

public class EstimateChargeCategoryTotal
{
	public decimal Hours { get; set; }

	public decimal Amount { get; set; }

	public decimal Discount { get; set; }

	public decimal Aux { get; set; }

	public EstimateType EffectiveStage { get; set; }

	public ChargeCategorySubType ChargeSubType { get; set; }

	public EstimateChargeCategoryStageTotalCollection StageTotalCollection { get; set; }

	public EstimateChargeCategoryTotal()
	{
		EffectiveStage = EstimateType.NoEstimate;
		Hours = 0.00m;
		Amount = 0.00m;
		Discount = 0.00m;
		Aux = 0.00m;
		ChargeSubType = ChargeCategorySubType.LbrBody;
		StageTotalCollection = new EstimateChargeCategoryStageTotalCollection();
	}

	public static EstimateChargeCategoryTotal operator -(EstimateChargeCategoryTotal chargeCategory1Total, EstimateChargeCategoryTotal chargeCategory2Total)
	{
		return new EstimateChargeCategoryTotal
		{
			Amount = chargeCategory1Total.Amount - chargeCategory2Total.Amount,
			Discount = chargeCategory1Total.Discount - chargeCategory2Total.Discount,
			Hours = chargeCategory1Total.Hours - chargeCategory2Total.Hours,
			EffectiveStage = chargeCategory1Total.EffectiveStage,
			ChargeSubType = chargeCategory1Total.ChargeSubType,
			StageTotalCollection = chargeCategory1Total.StageTotalCollection - chargeCategory2Total.StageTotalCollection
		};
	}
}
