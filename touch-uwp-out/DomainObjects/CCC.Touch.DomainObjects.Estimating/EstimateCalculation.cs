using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Estimating;

public sealed class EstimateCalculation
{
	public decimal PreTaxAmount { get; set; }

	public int? StorageDays { get; set; }

	public decimal DeductibleAmount { get; set; }

	public decimal XMSReplaceCost { get; set; }

	public decimal TMSReplaceCost { get; set; }

	public int LKQPartNotificationCount { get; set; }

	public int LKQPartAcceptanceCount { get; set; }

	public int AMPartNotificationCount { get; set; }

	public bool AirBagInvolved { get; set; }

	public decimal NetRepairCost { get; set; }

	public decimal OtherDiscountAmount { get; set; }

	public decimal? PaintSupplyAmount { get; set; }

	public decimal? PaintSupplyDiscountAmount { get; set; }

	public decimal PreTaxDiscount { get; set; }

	public EstimateCalculationPrintImage PrintImage { get; set; }

	public EstimateCalculation Clone()
	{
		EstimateCalculation estimateCalculation = (EstimateCalculation)MemberwiseClone();
		if (PrintImage != null)
		{
			estimateCalculation.PrintImage = PrintImage.Clone();
		}
		return estimateCalculation;
	}

	public void Set(EstimateCalculation estimateCalculation)
	{
		Guard.RequireIsNotNull(estimateCalculation, "estimateCalculation");
		Copier<EstimateCalculation>.CopyTo(estimateCalculation, this);
	}

	public override string ToString()
	{
		return new
		{
			PreTaxAmount, StorageDays, DeductibleAmount, XMSReplaceCost, TMSReplaceCost, LKQPartNotificationCount, LKQPartAcceptanceCount, AMPartNotificationCount, AirBagInvolved, NetRepairCost,
			OtherDiscountAmount, PaintSupplyAmount, PaintSupplyDiscountAmount, PreTaxDiscount
		}.ToString();
	}

	public void Reset()
	{
		Copier<EstimateCalculation>.CopyTo(new EstimateCalculation(), this);
	}
}
