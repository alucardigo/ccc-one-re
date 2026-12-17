using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class RmUnabridgedMake
{
	private string _makeCode;

	private int _beginYear;

	private int? _endYear;

	[DataMember(Name = "mc")]
	public string MakeCode
	{
		get
		{
			return _makeCode;
		}
		set
		{
			Guard.AssertIsValidString("UnabridgedRmVehicle.MakeCode", value, 1, 4);
			_makeCode = value;
		}
	}

	[DataMember(Name = "by")]
	public int BeginYear
	{
		get
		{
			return _beginYear;
		}
		set
		{
			Guard.AssertRange("UnabridgedRmVehicle.BeginYear", value, 1950, 2100);
			_beginYear = value;
		}
	}

	[DataMember(Name = "ey")]
	public int? EndYear
	{
		get
		{
			return _endYear;
		}
		set
		{
			if (value.HasValue)
			{
				Guard.AssertRange("UnabridgedRmVehicle.EndYear", value.Value, 1950, 2100);
			}
			_endYear = value;
		}
	}
}
