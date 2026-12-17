using System;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Workfile;

public class PwayWorkfile
{
	public string FolderID { get; set; }

	public string LocalID { get; set; }

	public string SectionID { get; set; }

	public string UnitType { get; set; }

	public string Status { get; set; }

	public string Origin { get; set; }

	public string CommStatus { get; set; }

	public DateTime DateCreated { get; set; }

	public DateTime? CheckOutExpirationDate { get; set; }

	public bool IsMaster { get; set; }

	public bool? IsModified { get; set; }

	public string ClaimType { get; set; }

	public int ClaimTypeID { get; set; }

	public string TrackingID { get; set; }

	public VersionInfo VersionInformation { get; set; }

	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public PwayWorkfile()
	{
		DateCreated = DateTime.Now;
		ClientID = Guid.NewGuid();
	}
}
