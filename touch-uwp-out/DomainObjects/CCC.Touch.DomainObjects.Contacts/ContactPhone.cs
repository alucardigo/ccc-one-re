using System;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Contacts;

public class ContactPhone
{
	public string AreaCode { get; set; }

	public string CountryCode { get; set; }

	public string Prefix { get; set; }

	public string Number { get; set; }

	public string Extension { get; set; }

	public ContactPhoneType? Type { get; set; }

	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public ContactPhone()
	{
		ClientID = Guid.NewGuid();
		TrackingFlag = TrackableFlag.New;
	}

	public bool IsEmpty()
	{
		if (Type.HasValue && !string.IsNullOrEmpty(AreaCode) && !string.IsNullOrEmpty(Prefix))
		{
			return string.IsNullOrEmpty(Number);
		}
		return true;
	}

	public ContactPhone Clone()
	{
		return (ContactPhone)MemberwiseClone();
	}
}
