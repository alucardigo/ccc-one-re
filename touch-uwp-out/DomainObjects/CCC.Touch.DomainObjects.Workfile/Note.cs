using System;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Workfile;

public class Note
{
	public string NoteText { get; set; }

	public NoteType? NoteType { get; set; }

	public DateTime? CreatedDateTime { get; set; }

	public DateTime? ModifiedDateTime { get; set; }

	public string UserID { get; set; }

	public string CompanyID { get; set; }

	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public Note()
	{
		ClientID = Guid.NewGuid();
	}
}
