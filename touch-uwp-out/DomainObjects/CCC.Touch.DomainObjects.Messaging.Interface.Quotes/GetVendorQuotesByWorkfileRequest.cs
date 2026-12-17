namespace CCC.Touch.DomainObjects.Messaging.Interface.Quotes;

public sealed class GetVendorQuotesByWorkfileRequest
{
	public int RepairFacilityId { get; set; }

	public long WorkfileId { get; set; }

	public string VehicleMakeCode { get; set; }
}
