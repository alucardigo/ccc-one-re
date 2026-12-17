namespace CCC.Touch.DomainObjects.Estimating;

public sealed class EstimatePartTracking
{
	public int QuantityOrdered { get; set; }

	public int QuantityReceived { get; set; }

	public bool IsBackOrdered { get; set; }

	public string VendorCode { get; set; }

	public decimal? ListAmount { get; set; }

	public bool IsChange { get; set; }
}
