using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Lobby;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

[DataContract(Name = "gwr")]
public sealed class GetWorkfileResponse
{
	[DataMember(Name = "l")]
	public bool IsWorkfileLatest { get; set; }

	[DataMember(Name = "d")]
	public WorkfileDocument Document { get; set; }

	public long? LobbyFormId { get; set; }

	[DataMember(Name = "lu")]
	public FullUserLockStamp LockUserStamp { get; set; }

	[DataMember(Name = "s")]
	public string StandardVehicleId { get; set; }

	[DataMember(Name = "m")]
	public string MotorChapterId { get; set; }

	[DataMember(Name = "ld")]
	public LobbyFormData LobbyForm { get; set; }

	[DataMember(Name = "lr")]
	public LobbyRepairerSettings LobbyRepairerSettings { get; set; }
}
