namespace CCC.Touch.DomainObjects.Estimating.LineData;

public sealed class EstimatePriceLaborInfo
{
	public EstimateManagementReportAccessType AlternateDataType { get; set; }

	public decimal? LaborAmount { get; set; }

	public decimal? PriceAmount { get; set; }

	public decimal? RefAmount { get; set; }

	public int? Result { get; set; }
}
