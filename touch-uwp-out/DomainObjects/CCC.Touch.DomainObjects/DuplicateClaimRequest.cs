namespace CCC.Touch.DomainObjects;

public sealed class DuplicateClaimRequest
{
	public int RepairFacilityId { get; set; }

	public string CarrierCode { get; set; }

	public string ClaimNumber { get; set; }
}
