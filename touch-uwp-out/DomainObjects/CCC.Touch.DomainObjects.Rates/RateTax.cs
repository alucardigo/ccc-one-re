using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Rates;

public class RateTax
{
	public bool IsApplicable { get; set; }

	public decimal Rate { get; set; }

	public List<RateTaxTier> TaxTiers { get; set; }

	public TaxType Type { get; set; }
}
