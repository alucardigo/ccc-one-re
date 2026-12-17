namespace CCC.Touch.DomainObjects.Estimating.Totals;

public sealed class EstimateTaxTierTotal
{
	public decimal Rate { get; set; }

	public decimal Surcharge { get; set; }

	public decimal Amount { get; set; }

	public decimal Bottom { get; set; }

	public decimal TaxableAmount { get; set; }
}
