using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class TireDealer
{
	private short _dealerID;

	private int _priceID;

	private string _name;

	private string _address;

	private string _city;

	private string _state;

	private string _zip;

	private string _zipExtension;

	private string _phone1;

	private string _phone2;

	[DataMember(Name = "id")]
	public short DealerID
	{
		get
		{
			return _dealerID;
		}
		set
		{
			_dealerID = value;
		}
	}

	[DataMember(Name = "pid")]
	public int PriceID
	{
		get
		{
			return _priceID;
		}
		set
		{
			_priceID = value;
		}
	}

	[DataMember(Name = "nm")]
	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("name", value, 1, 50);
			_name = value;
		}
	}

	[DataMember(Name = "a1")]
	public string Address
	{
		get
		{
			return _address;
		}
		set
		{
			Guard.AssertIsValidString("address", value, 0, 50);
			_address = value;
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
			Guard.AssertIsValidString("city", value, 0, 50);
			_city = value;
		}
	}

	[DataMember(Name = "s")]
	public string State
	{
		get
		{
			return _state;
		}
		set
		{
			Guard.AssertIsValidString("state", value, 0, 50);
			_state = value;
		}
	}

	[DataMember(Name = "z")]
	public string Zip
	{
		get
		{
			return _zip;
		}
		set
		{
			Guard.AssertIsValidString("zip", value, 5, 5, isNullValid: true);
			_zip = value ?? string.Empty;
		}
	}

	[DataMember(Name = "ze")]
	public string ZipExtension
	{
		get
		{
			return _zipExtension;
		}
		set
		{
			Guard.AssertIsValidString("zipExtension", value, 4, 4, isNullValid: true);
			_zipExtension = value ?? string.Empty;
		}
	}

	[DataMember(Name = "p1")]
	public string Phone1
	{
		get
		{
			return _phone1;
		}
		set
		{
			Guard.AssertIsValidString("phone1", value, 10, 10, isNullValid: true);
			_phone1 = value ?? string.Empty;
		}
	}

	[DataMember(Name = "p2")]
	public string Phone2
	{
		get
		{
			return _phone2;
		}
		set
		{
			Guard.AssertIsValidString("phone2", value, 10, 10, isNullValid: true);
			_phone2 = value ?? string.Empty;
		}
	}
}
