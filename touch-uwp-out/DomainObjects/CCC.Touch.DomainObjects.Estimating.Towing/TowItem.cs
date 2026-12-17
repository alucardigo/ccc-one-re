using System;

namespace CCC.Touch.DomainObjects.Estimating.Towing;

public sealed class TowItem
{
	public int TowNumber { get; set; }

	public DateTime? TowDate { get; set; }

	public bool IsVehicleImpounded { get; set; }

	public TowProvider TowProvider { get; set; }

	public TowCharges TowCharges { get; set; }

	public TowStorageInformation StorageInformation { get; set; }

	public TowItem()
	{
		TowProvider = new TowProvider();
		TowCharges = new TowCharges();
		StorageInformation = new TowStorageInformation();
	}
}
