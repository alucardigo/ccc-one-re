using System;

namespace CCC.Touch.DomainObjects.Estimating;

public class BookmarkNotes
{
	private string _comment;

	public string FirstName { get; set; }

	public string LastName { get; set; }

	public DateTime CreationDate { get; set; }

	public string Comment
	{
		get
		{
			return _comment.Replace("\n", string.Empty).Replace("\r", string.Empty);
		}
		set
		{
			_comment = value;
		}
	}

	public string Name => string.Format("{0} {1}", new object[2] { FirstName, LastName });

	public void SetNotesInfo(string firstName, string lastName, DateTime creationDate)
	{
		FirstName = firstName;
		LastName = lastName;
		CreationDate = creationDate;
	}

	public string GetLabelInfo()
	{
		return string.Format("{0} {1} ({2:MM/dd/yyyy hh:mm tt}):", new object[3] { FirstName, LastName, CreationDate });
	}
}
