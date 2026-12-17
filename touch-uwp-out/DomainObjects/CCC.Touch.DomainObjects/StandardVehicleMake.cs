using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class StandardVehicleMake
{
	private string _makeCode;

	private string _makeName;

	[DataMember(Name = "c")]
	public string MakeCode
	{
		get
		{
			return _makeCode;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicleMakes.MakeCode", value, 1, 4);
			_makeCode = value;
		}
	}

	[DataMember(Name = "e")]
	public string MakeName
	{
		get
		{
			return _makeName;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicleMakes.MakeName", value, 1, 50);
			_makeName = value;
		}
	}
}
