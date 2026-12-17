namespace CCC.Touch.DomainObjects;

public class VinDecodeRequest
{
	public int RepairFacilityID { get; set; }

	public string Vin { get; set; }

	public bool SearchExisting { get; set; }
}
