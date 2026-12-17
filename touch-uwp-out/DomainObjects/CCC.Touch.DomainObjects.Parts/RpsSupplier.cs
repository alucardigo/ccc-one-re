using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Parts;

[DataContract]
public sealed class RpsSupplier
{
	private string _name;

	private string _address1;

	private string _address2;

	private string _city;

	private string _stateCode;

	private string _zipCode;

	private string _phoneNumber;

	private string _contactFirstName;

	private string _contactLastName;

	[DataMember(Name = "id")]
	public long Id { get; set; }

	[DataMember(Name = "n")]
	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("Name", value, 1, 30);
			_name = value;
		}
	}

	[DataMember(Name = "a1")]
	public string Address1
	{
		get
		{
			return _address1;
		}
		set
		{
			Guard.AssertIsValidString("Address1", value, 0, 30, isNullValid: true);
			_address1 = value;
		}
	}

	[DataMember(Name = "a2")]
	public string Address2
	{
		get
		{
			return _address2;
		}
		set
		{
			Guard.AssertIsValidString("Address2", value, 0, 30, isNullValid: true);
			_address2 = value;
		}
	}

	[DataMember(Name = "c")]
	public string City
	{
		get
		{
			return _city;
		}
		set
		{
			Guard.AssertIsValidString("City", value, 0, 15, isNullValid: true);
			_city = value;
		}
	}

	[DataMember(Name = "s")]
	public string State
	{
		get
		{
			return _stateCode;
		}
		set
		{
			Guard.AssertIsValidString("State", value, 0, 2, isNullValid: true);
			_stateCode = value;
		}
	}

	[DataMember(Name = "z")]
	public string Zip
	{
		get
		{
			return _zipCode;
		}
		set
		{
			Guard.AssertIsValidString("Zip", value, 0, 5, isNullValid: true);
			_zipCode = value;
		}
	}

	[DataMember(Name = "pn")]
	public string PrimaryPhone
	{
		get
		{
			return _phoneNumber;
		}
		set
		{
			Guard.AssertIsValidString("Phone", value, 0, 10, isNullValid: true);
			_phoneNumber = value;
		}
	}

	[DataMember(Name = "cf")]
	public string ContactFirstName
	{
		get
		{
			return _contactFirstName;
		}
		set
		{
			Guard.AssertIsValidString("ContactFirstName", value, 0, 10, isNullValid: true);
			_contactFirstName = value;
		}
	}

	[DataMember(Name = "cl")]
	public string ContactLastName
	{
		get
		{
			return _contactLastName;
		}
		set
		{
			Guard.AssertIsValidString("ContactLastName", value, 0, 16, isNullValid: true);
			_contactLastName = value;
		}
	}

	public string CompanyName => null;

	public string SecondaryPhone => null;

	public string Fax => null;
}
