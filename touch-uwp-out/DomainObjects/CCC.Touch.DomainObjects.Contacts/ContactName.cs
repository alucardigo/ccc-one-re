using System;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Contacts;

public class ContactName
{
	public string FirstName { get; set; }

	public string MiddleName { get; set; }

	public string LastName { get; set; }

	public string Suffix { get; set; }

	public string Salutation { get; set; }

	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public ContactName()
	{
		ClientID = Guid.NewGuid();
	}
}
