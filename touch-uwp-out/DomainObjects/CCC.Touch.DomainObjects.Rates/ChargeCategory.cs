namespace CCC.Touch.DomainObjects.Rates;

public class ChargeCategory
{
	public ChargeCategoryType Type { get; set; }

	public ChargeCategorySubType SubType { get; set; }

	public string Label { get; set; }

	public string Abbreviation { get; set; }

	public bool IsPermanent { get; set; }

	public RateHistory RateHistory { get; set; }

	public MarkupRateHistory MarkupHistory { get; set; }

	public DiscountRateHistory DiscountHistory { get; set; }

	public ApplicableTax ApplicableTax { get; set; }

	public ChargeCategory()
	{
		RateHistory = new RateHistory();
		MarkupHistory = new MarkupRateHistory();
		DiscountHistory = new DiscountRateHistory();
		ApplicableTax = new ApplicableTax();
	}
}
