namespace CCC.Touch.DomainObjects.Rates;

public class Tax
{
	public TaxType Type { get; set; }

	public string Label { get; set; }

	public bool IsPermanent { get; set; }

	public bool IsAfterOtherTaxes { get; set; }

	public TaxRateHistory TaxRateHistory { get; set; }

	public bool IsTaxTiered { get; set; }

	public bool CanBeApplied { get; set; }
}
