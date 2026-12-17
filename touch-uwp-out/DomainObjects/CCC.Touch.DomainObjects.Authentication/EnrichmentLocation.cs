using System.Diagnostics;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Authentication;

public sealed class EnrichmentLocation
{
	[DebuggerBrowsable(DebuggerBrowsableState.Never)]
	private string _name;

	[DebuggerBrowsable(DebuggerBrowsableState.Never)]
	private string _licenseNumber;

	[DebuggerBrowsable(DebuggerBrowsableState.Never)]
	private string _externalVantiveLocationId;

	[DebuggerBrowsable(DebuggerBrowsableState.Never)]
	private string _externalMailboxId;

	public int Id { get; set; }

	public string Name
	{
		[DebuggerStepThrough]
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("RepairFacilityName", value, 1, 50);
			_name = value;
		}
	}

	public string LicenseNumber
	{
		[DebuggerStepThrough]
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

	public string ExternalMailboxId
	{
		[DebuggerStepThrough]
		get
		{
			return _externalMailboxId;
		}
		set
		{
			Guard.AssertIsValidString("ExternalMailboxID", value, 1, 20);
			_externalMailboxId = value;
		}
	}

	public string ExternalVantiveLocationId
	{
		[DebuggerStepThrough]
		get
		{
			return _externalVantiveLocationId;
		}
		set
		{
			Guard.AssertIsValidString("ExternalVantiveLocationID", value, 1, 20);
			_externalVantiveLocationId = value;
		}
	}
}
