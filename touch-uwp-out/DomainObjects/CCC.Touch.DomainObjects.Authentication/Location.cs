using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Authentication;

public class Location
{
	private int _id;

	private string _name;

	private string _licenseNumber;

	private string _externalVantiveLocationID;

	private string _externalMailboxID;

	public int Id
	{
		get
		{
			return _id;
		}
		set
		{
			_id = value;
		}
	}

	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("Name", value, 1);
			_name = value;
		}
	}

	public string LicenseNumber
	{
		get
		{
			return _licenseNumber;
		}
		set
		{
			Guard.AssertIsValidString("LicenseNumber", value, 1, 20);
			_licenseNumber = value;
		}
	}

	public long ExternalLocationId { get; set; }

	public long ExternalDlCustId { get; set; }

	public string ExternalVantiveLocationId
	{
		get
		{
			return _externalVantiveLocationID;
		}
		set
		{
			Guard.AssertIsValidString("ExternalVantiveLocationID", value, 1, 20, isNullValid: true);
			_externalVantiveLocationID = value;
		}
	}

	public string ExternalMailboxId
	{
		get
		{
			return _externalMailboxID;
		}
		set
		{
			Guard.AssertIsValidString("ExternalMailboxID", value, 1, 20, isNullValid: true);
			_externalMailboxID = value;
		}
	}

	public Location()
	{
	}

	public Location(EnrichmentLocation location)
	{
		Id = location.Id;
		Name = location.Name;
		LicenseNumber = location.LicenseNumber;
		ExternalLocationId = location.ExternalLocationId;
		ExternalDlCustId = location.ExternalDlCustId;
		ExternalVantiveLocationId = location.ExternalVantiveLocationId;
		ExternalMailboxId = location.ExternalMailboxId;
	}
}
