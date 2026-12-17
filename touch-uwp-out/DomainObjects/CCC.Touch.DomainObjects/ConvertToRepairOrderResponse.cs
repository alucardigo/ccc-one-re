using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.User;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.DomainObjects;

public sealed class ConvertToRepairOrderResponse
{
	[DataMember(Name = "l")]
	public bool IsWorkfileLatest { get; set; }

	[DataMember(Name = "d")]
	public WorkfileDocument Document { get; set; }

	[DataMember(Name = "lu")]
	public UserLockStamp LockUserStamp { get; set; }

	[DataMember(Name = "s")]
	public string StandardVehicleId { get; set; }

	[DataMember(Name = "m")]
	public string MotorChapterId { get; set; }

	[DataMember(Name = "r")]
	public WorkfileUpdateResult Result { get; set; }
}
