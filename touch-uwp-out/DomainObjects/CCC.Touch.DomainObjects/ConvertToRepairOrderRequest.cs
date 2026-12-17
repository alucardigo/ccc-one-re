using CCC.Touch.DomainObjects.User;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public sealed class ConvertToRepairOrderRequest
{
	private string _number;

	public int RepairFacilityId { get; set; }

	public long Id { get; set; }

	public string Number
	{
		get
		{
			return _number;
		}
		set
		{
			Guard.AssertIsValidString("Number", value, 1, 20, isNullValid: true);
			_number = value;
		}
	}

	public UserLockStamp LockStamp { get; set; }

	public WorkfileStage Stage { get; set; }

	public long? EstimateId { get; set; }

	public bool AquireLock { get; set; }

	public bool? IsAdpDmsLinked { get; set; }

	public string AdpDmsVehModel { get; set; }
}
