namespace CCC.Touch.DomainObjects.Rules;

public sealed class ReportRules
{
	public SupplementReportFormat SupplementReportFormat { get; set; }

	public bool PrintZeros { get; set; }

	public bool PrintRecall { get; set; }

	public bool PrintUnderwritingCompany { get; set; }

	public bool PrintAltPartsUsagePage { get; set; }

	public bool PrintAllowSubletGlassTotalAdjustments { get; set; }

	public ReportRules()
	{
		SupplementReportFormat = SupplementReportFormat.WithSummary;
		PrintZeros = false;
		PrintRecall = false;
		PrintUnderwritingCompany = false;
		PrintAltPartsUsagePage = false;
		PrintAllowSubletGlassTotalAdjustments = false;
	}

	public ReportRules Clone()
	{
		return (ReportRules)MemberwiseClone();
	}
}
