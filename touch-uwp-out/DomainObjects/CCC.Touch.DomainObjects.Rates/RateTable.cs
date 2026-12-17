using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Rates;

public class RateTable
{
	public bool AllowTierTax { get; set; }

	public List<RateChargeCategory> ChargeCategories { get; set; }

	public string Code { get; set; }

	public string Description { get; set; }

	public bool IsRatePercentDiscount { get; set; }

	public bool IsTaxTiered { get; set; }

	public decimal PartsMarkup { get; set; }

	public double PreTaxDiscountDollar { get; set; }

	public double PreTaxDiscountRate { get; set; }

	public List<RateTax> Taxes { get; set; }
}
