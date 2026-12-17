using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Estimating.Totals;

public class EstimateTaxTotal
{
	public EstimateType EffectiveStage { get; set; }

	public decimal Amount { get; set; }

	public decimal TaxableAmount { get; set; }

	public TaxType TaxType { get; set; }

	public EstimateTaxTotal()
	{
		EffectiveStage = EstimateType.Default;
		TaxableAmount = 0.00m;
		Amount = 0.00m;
		TaxType = TaxType.Sales;
	}

	public static EstimateTaxTotal operator -(EstimateTaxTotal total1, EstimateTaxTotal total2)
	{
		Guard.Require(total1.TaxType == total2.TaxType, "Invalid tax type detected.");
		return new EstimateTaxTotal
		{
			TaxType = total1.TaxType,
			Amount = total1.Amount - total2.Amount,
			TaxableAmount = total1.TaxableAmount - total2.TaxableAmount
		};
	}
}
