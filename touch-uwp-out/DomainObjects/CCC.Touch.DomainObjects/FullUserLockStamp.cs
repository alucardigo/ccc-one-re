using CCC.Touch.DomainObjects.User;

namespace CCC.Touch.DomainObjects;

public sealed class FullUserLockStamp : UserLockStamp
{
	public string Name { get; set; }

	public string DisplayName
	{
		get
		{
			if (!string.IsNullOrEmpty(WorkerDisplayName))
			{
				return WorkerDisplayName;
			}
			return Name;
		}
	}

	public string WorkerDisplayName { get; set; }
}
