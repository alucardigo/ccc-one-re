namespace CCC.Touch.DomainObjects.Profiles.Rates;

public class CpmProfileRateStructChargeCategory
{
	public long RateStructId { get; set; }

	public byte? ChargeCategoryTypeId { get; set; }

	public byte? SubTypeId { get; set; }

	public string Label { get; set; }

	public string Abbreviation { get; set; }

	public bool? IsPermanent { get; set; }

	public int? RateHistoryId { get; set; }

	public int? MarkupRateHistoryId { get; set; }

	public int? DiscountRateHistoryId { get; set; }

	public int? ChargeCategoryApplicableTaxId { get; set; }
}
