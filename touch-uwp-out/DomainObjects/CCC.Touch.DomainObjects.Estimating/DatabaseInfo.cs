using System;

namespace CCC.Touch.DomainObjects.Estimating;

public class DatabaseInfo
{
	public string Id { get; set; }

	public DateTime? CDDate { get; set; }

	public DateTime? DBDate { get; set; }

	public DatabaseInfo Clone()
	{
		return (DatabaseInfo)MemberwiseClone();
	}
}
