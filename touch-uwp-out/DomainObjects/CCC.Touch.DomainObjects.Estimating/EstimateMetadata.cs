namespace CCC.Touch.DomainObjects.Estimating;

public class EstimateMetadata
{
	public EstimateVersion CurrentVersion { get; set; }

	public decimal Total { get; set; }

	public EstimateVersion[] Versions { get; set; }
}
