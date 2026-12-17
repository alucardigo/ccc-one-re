using System;

namespace CCC.Touch.DomainObjects.Profiles;

public class CpmProfileComponent
{
	public int ProfileID { get; set; }

	public CpmProfileComponentType ComponentTypeID { get; set; }

	public byte[] ComponentData { get; set; }

	public DateTime? CreatedDateTime { get; set; }

	public DateTime? ModifiedDateTime { get; set; }
}
