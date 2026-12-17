namespace CCC.Touch.DomainObjects.Rules;

public sealed class TotalsRules
{
	public bool AllowBodySupply { get; set; }

	public bool IncludeBlankOperationHours { get; set; }

	public bool IncludeRIHours { get; set; }

	public bool IncludeReplaceSectionHours { get; set; }

	public bool IncludeRepairHours { get; set; }

	public bool AddTowingCharges { get; set; }

	public bool AddStorageCharges { get; set; }

	public bool AddEpcCharges { get; set; }

	public DeductibleInclude UseDeductibleInEstimate { get; set; }

	public TotalsRules()
	{
		AllowBodySupply = true;
		IncludeBlankOperationHours = false;
		IncludeRIHours = false;
		IncludeReplaceSectionHours = true;
		IncludeRepairHours = true;
		AddTowingCharges = true;
		AddStorageCharges = true;
		AddEpcCharges = true;
		UseDeductibleInEstimate = DeductibleInclude.EstimateTotals;
	}

	public TotalsRules Clone()
	{
		return (TotalsRules)MemberwiseClone();
	}
}
