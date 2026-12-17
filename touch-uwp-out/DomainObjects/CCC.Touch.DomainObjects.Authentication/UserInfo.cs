namespace CCC.Touch.DomainObjects.Authentication;

public class UserInfo
{
	public string LoginId { get; set; }

	public bool Enabled { get; set; }

	public LogonUserName Name { get; set; }

	public int UserId { get; set; }

	public int WorkerId { get; set; }

	public string DisplayName { get; set; }

	public PermissionsCollection Permissions { get; set; }

	public UserLocationsCollection Locations { get; set; }

	public UserInfo()
	{
		Permissions = new PermissionsCollection();
		Locations = new UserLocationsCollection();
	}
}
