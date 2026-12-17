namespace CCC.Touch.DomainObjects.Profiles.Rates;

public class CpmProfileRateStructTax
{
	public long RateStructId { get; set; }

	public short? RateStructTaxTypeId { get; set; }

	public string Label { get; set; }

	public bool? IsPermanent { get; set; }

	public bool? IsAfterOtherTaxes { get; set; }

	public int? RefCount { get; set; }

	public bool? IsTaxTiered { get; set; }

	public bool? CanBeApplied { get; set; }

	public int? RateHistoryId { get; set; }
}
