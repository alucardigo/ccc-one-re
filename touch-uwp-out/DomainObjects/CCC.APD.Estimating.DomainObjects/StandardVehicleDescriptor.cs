using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class StandardVehicleDescriptor
{
	private string _standardVehicleId;

	private short _year;

	private string _makeCode;

	private string _modelNumber;

	private string _modelCode;

	private string _bodyStyleCode;

	private string _engineCode;

	private string _typeCode;

	private string _optionGroupCode;

	private string _regionCode;

	private string _motorChapterId;

	private string _motorSubId;

	[DataMember(Name = "id")]
	public string StandardVehicleId
	{
		get
		{
			return _standardVehicleId;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.StandardVehicleId", value, 4, 4);
			_standardVehicleId = value;
		}
	}

	[DataMember(Name = "vy")]
	public short Year
	{
		get
		{
			return _year;
		}
		set
		{
			Guard.AssertRange("StandardVehicle.VehicleYear", value, (short)1950, (short)2050);
			_year = value;
		}
	}

	[DataMember(Name = "ma")]
	public string MakeCode
	{
		get
		{
			return _makeCode;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.MakeCode", value, 1, 4);
			_makeCode = value;
		}
	}

	[DataMember(Name = "mn")]
	public string ModelNumber
	{
		get
		{
			return _modelNumber;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.ModelNumber", value, 0, 10, isNullValid: true);
			_modelNumber = value;
		}
	}

	[DataMember(Name = "mc")]
	public string ModelCode
	{
		get
		{
			return _modelCode;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.ModelCode", value, 3, 4);
			_modelCode = value;
		}
	}

	[DataMember(Name = "b")]
	public string BodyStyleCode
	{
		get
		{
			return _bodyStyleCode;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.BodyStyleCode", value, 1, 1);
			_bodyStyleCode = value;
		}
	}

	[DataMember(Name = "e")]
	public string EngineCode
	{
		get
		{
			return _engineCode;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.EngineCode", value, 2, 4);
			_engineCode = value;
		}
	}

	[DataMember(Name = "vt")]
	public string TypeCode
	{
		get
		{
			return _typeCode;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.VehicleTypeCode", value, 1, 1);
			_typeCode = value;
		}
	}

	[DataMember(Name = "o")]
	public string OptionGroupCode
	{
		get
		{
			return _optionGroupCode;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.OptionGroupCode", value, 4, 4, isNullValid: true);
			_optionGroupCode = value;
		}
	}

	[DataMember(Name = "r")]
	public string RegionCode
	{
		get
		{
			return _regionCode;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.RegionCode", value, 4, 4, isNullValid: true);
			_regionCode = value;
		}
	}

	[DataMember(Name = "m")]
	public string MotorChapterId
	{
		get
		{
			return _motorChapterId;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.MotorChapterId", value, 7, 7, isNullValid: true);
			_motorChapterId = value;
		}
	}

	[DataMember(Name = "s")]
	public string MotorSubId
	{
		get
		{
			return _motorSubId;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.MotorSubId", value, 1, 3, isNullValid: true);
			_motorSubId = value;
		}
	}

	[DataMember(Name = "a")]
	public bool IsActive { get; set; }
}
