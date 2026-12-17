namespace CCC.Touch.DomainObjects.Rates;

public class RateStruct
{
	public string Type { get; set; }

	public string Code { get; set; }

	public string Description { get; set; }

	public bool IsTaxTiered { get; set; }

	public TaxCollection Taxes { get; set; }

	public ChargeCategoryCollection ChargeCategories { get; set; }

	public RateHistoryCollection RateHistory { get; set; }

	public RateStruct()
	{
		Taxes = new TaxCollection();
		ChargeCategories = new ChargeCategoryCollection();
		RateHistory = new RateHistoryCollection();
	}
}
