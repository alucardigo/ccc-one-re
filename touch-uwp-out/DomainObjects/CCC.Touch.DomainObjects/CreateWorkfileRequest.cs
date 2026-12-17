using System.Collections.Generic;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Attachments;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.DomainObjects.Vehicle;

namespace CCC.Touch.DomainObjects;

public sealed class CreateWorkfileRequest
{
	public int RepairFacilityId { get; set; }

	public long? ItemId { get; set; }

	public string MotorChapterId { get; set; }

	public string MotorSubId { get; set; }

	public StandardVehicle StandardVehicle { get; set; }

	public Contact VehicleOwnerContact { get; set; }

	public VehicleData VehicleData { get; set; }

	public short? VinDecodeMessageId { get; set; }

	public List<WorkfileAttachment> Attachments { get; set; }
}
