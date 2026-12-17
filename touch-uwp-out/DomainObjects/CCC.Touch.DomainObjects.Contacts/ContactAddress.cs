using System.Diagnostics;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Contacts;

public class ContactAddress
{
	private ContactAddressType _type = ContactAddressType.Home;

	private string _streetAddress;

	private string _streetAddress2;

	private string _city;

	private string _stateCode;

	private string _zip;

	private string _zipExtension;

	private string _county;

	private string _countryCode;

	public string CountryCode
	{
		get
		{
			return _countryCode;
		}
		set
		{
			_countryCode = value.SafeTrim();
		}
	}

	public ContactAddressType Type
	{
		get
		{
			return _type;
		}
		set
		{
			_type = value;
		}
	}

	public string StreetAddress
	{
		get
		{
			return _streetAddress;
		}
		set
		{
			_streetAddress = value.SafeTrim();
		}
	}

	public string StreetAddress2
	{
		get
		{
			return _streetAddress2;
		}
		set
		{
			_streetAddress2 = value.SafeTrim();
		}
	}

	public string City
	{
		get
		{
			return _city;
		}
		set
		{
			_city = value.SafeTrim();
		}
	}

	public string StateCode
	{
		get
		{
			return _stateCode;
		}
		set
		{
			_stateCode = value.SafeTrim();
		}
	}

	public string Zip
	{
		get
		{
			return _zip;
		}
		set
		{
			_zip = value.SafeTrim();
		}
	}

	public string ZipExtension
	{
		get
		{
			return _zipExtension;
		}
		set
		{
			_zipExtension = value.SafeTrim();
		}
	}

	public string County
	{
		[DebuggerStepThrough]
		get
		{
			return _county;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("County", text, 0, 30, isNullValid: true);
			_county = text;
		}
	}

	public string EmailAddress { get; set; }

	public bool IsEmpty
	{
		get
		{
			if (string.IsNullOrEmpty(_streetAddress) && string.IsNullOrEmpty(_streetAddress2) && string.IsNullOrEmpty(_city) && string.IsNullOrEmpty(_stateCode))
			{
				return string.IsNullOrEmpty(_zip);
			}
			return false;
		}
	}

	public ContactAddress()
	{
	}

	public ContactAddress(ContactAddressType type)
		: this()
	{
		_type = type;
	}

	public ContactAddress Clone()
	{
		return (ContactAddress)MemberwiseClone();
	}
}
