using System;

namespace CCC.Touch.DomainObjects.Authentication;

public sealed class LoginResult
{
	public CompanyInfo CompanyInfo { get; set; }

	public UserInfo UserInfo { get; set; }

	public string DetailResultCode { get; set; }

	public Guid SessionKey { get; set; }

	public bool IsClientVersionOld { get; set; }

	public int HomeLocationId { get; set; }

	public LoginResult()
	{
		CompanyInfo = new CompanyInfo();
		UserInfo = new UserInfo();
	}
}
