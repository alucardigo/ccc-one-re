using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class ProfileStorageProperties
{
	public ProfileType Type { get; set; }

	public string Code { get; set; }

	public string ParentCode { get; set; }

	public int? OwnerCode { get; set; }

	public string LocationName { get; set; }

	public string LocationCity { get; set; }

	public string CompanyName { get; set; }

	public int HashCode { get; set; }

	public Dictionary<ProfileComponentType, string> Components { get; set; }

	public ProfileStorageProperties()
	{
		Components = new Dictionary<ProfileComponentType, string>();
	}
}
