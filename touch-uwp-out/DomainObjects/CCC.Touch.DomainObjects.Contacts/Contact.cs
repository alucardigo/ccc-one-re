using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.CommonType;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Workfile;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Contacts;

public class Contact : Person
{
	private TrackableFlag _trackingFlag;

	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag
	{
		get
		{
			return _trackingFlag;
		}
		set
		{
			_trackingFlag = value;
			ContactName.TrackingFlag = _trackingFlag;
			if (PrimaryPhone != null)
			{
				PrimaryPhone.TrackingFlag = _trackingFlag;
			}
			if (SecondaryPhone != null)
			{
				SecondaryPhone.TrackingFlag = _trackingFlag;
			}
			if (PrimaryFax != null)
			{
				PrimaryFax.TrackingFlag = _trackingFlag;
			}
			if (Note != null)
			{
				Note.TrackingFlag = _trackingFlag;
			}
		}
	}

	public int? Id { get; set; }

	public ContactType ContactType { get; set; }

	public ContactVehicleOwnerType? ContactVehicleOwnerType { get; set; }

	public string CompanyName { get; set; }

	public string DriversLicenseNumber { get; set; }

	public string SocialSecurityNumber { get; set; }

	public string DriversLicenseState { get; set; }

	public InsurancePolicy InsurancePolicy { get; set; }

	public bool? IsContractCustomer { get; set; }

	public bool? IsPriorCustomer { get; set; }

	public PayerType? PayerType { get; set; }

	public Note Note { get; set; }

	public string ReferralName { get; set; }

	public string ReferralCode { get; set; }

	public string ReferralDescription { get; set; }

	public ContactPhone PrimaryPhone { get; set; }

	public ContactPhone SecondaryPhone { get; set; }

	public ContactPhone PrimaryFax { get; set; }

	public string Email { get; set; }

	public string LicenseStateCountryIndex { get; set; }

	public CCCStateStyle? LicenseStateStateStyle { get; set; }

	public string LicenseStateStateName { get; set; }

	public bool IsIndividual => string.IsNullOrEmpty(CompanyName);

	public CommPreferenceType? CommPreferenceType { get; set; }

	public byte? CommPreferencePhoneIndex { get; set; }

	public List<ContactPhone> SecondaryPhoneNumbers { get; set; }

	public bool? PrintCustomer { get; set; }

	public Contact()
	{
		ClientID = Guid.NewGuid();
		ContactName = new ContactName();
		Note = new Note();
		Addresses = new ContactAddressCollection();
		PrimaryPhone = new ContactPhone();
		SecondaryPhone = new ContactPhone();
		PrimaryFax = new ContactPhone();
		SecondaryPhoneNumbers = new List<ContactPhone>();
	}

	public Contact(ContactType contactType)
		: this()
	{
		ContactType = contactType;
	}
}
