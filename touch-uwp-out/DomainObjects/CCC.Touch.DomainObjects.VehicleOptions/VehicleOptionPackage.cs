using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.VehicleOptions;

[DataContract]
public sealed class VehicleOptionPackage
{
	private int _packageID;

	private string _packageName;

	private string _includedOptions;

	[DataMember(Name = "p")]
	public int PackageID
	{
		get
		{
			return _packageID;
		}
		set
		{
			_packageID = value;
		}
	}

	[DataMember(Name = "n")]
	public string PackageName
	{
		get
		{
			return _packageName;
		}
		set
		{
			Guard.AssertIsValidString("PackageName", value, 1, 150);
			_packageName = value;
		}
	}

	public short TotalIncludedOptions => (short)(_includedOptions.Length / 2);

	[DataMember(Name = "i")]
	public string IncludedOptions
	{
		get
		{
			return _includedOptions;
		}
		set
		{
			Guard.AssertIsValidString("IncludedOptions", value, 0);
			Guard.Require(value.Length % 2 == 0, "Invalid IncludedOptions string length");
			_includedOptions = value;
		}
	}
}
