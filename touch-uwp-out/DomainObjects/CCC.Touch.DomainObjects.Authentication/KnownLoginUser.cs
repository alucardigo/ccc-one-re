using System;

namespace CCC.Touch.DomainObjects.Authentication;

public class KnownLoginUser
{
	public string DisplayName { get; set; }

	public string UserName { get; set; }

	public string PinHash { get; set; }

	public DateTime? LastLoginDate { get; set; }
}
