using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public sealed class MotorChapterVehicleSearchCriteria
{
	private string _makeCode;

	private string _modelCode;

	[DataMember(Name = "y")]
	public short VehicleYear { get; set; }

	[DataMember(Name = "ma")]
	public string MakeCode
	{
		get
		{
			return _makeCode;
		}
		set
		{
			Guard.AssertIsValidString("MakeCode", value, 1, 4);
			_makeCode = value;
		}
	}

	[DataMember(Name = "mo")]
	public string ModelCode
	{
		get
		{
			return _modelCode;
		}
		set
		{
			Guard.AssertIsValidString("ModelCode", value, 3, 3);
			_modelCode = value;
		}
	}
}
