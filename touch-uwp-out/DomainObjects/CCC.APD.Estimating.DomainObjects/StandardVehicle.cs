using CCC.Touch.DomainObjects.Vehicle;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

public sealed class StandardVehicle
{
	private string _standardVehicleId;

	private short _year;

	private string _makeName;

	private string _makeCode;

	private string _modelName;

	private string _modelNumber;

	private string _modelCode;

	private string _bodyStyleName;

	private string _bodyStyleCode;

	private string _engineName;

	private string _engineCode;

	private string _typeCode;

	private string _optionGroupCode;

	private string _regionCode;

	private string _motorChapterId;

	private string _motorSubId;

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

	public string MakeName
	{
		get
		{
			return _makeName;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.MakeName", value, 1, 50);
			_makeName = value;
		}
	}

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

	public string ModelName
	{
		get
		{
			return _modelName;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.ModelName", value, 0, 100);
			_modelName = value;
		}
	}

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

	public string BodyStyleName
	{
		get
		{
			return _bodyStyleName;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.BodyStyleName", value, 0, 10);
			_bodyStyleName = value;
		}
	}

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

	public string EngineName
	{
		get
		{
			return _engineName;
		}
		set
		{
			Guard.AssertIsValidString("StandardVehicle.EngineName", value, 0, 110);
			_engineName = value;
		}
	}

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

	public string MotorChapterId
	{
		get
		{
			return _motorChapterId;
		}
		set
		{
			string text = value.SafeReplace("ZZZZZZZ", string.Empty);
			if (string.IsNullOrEmpty(text))
			{
				text = null;
			}
			Guard.AssertIsValidString("StandardVehicle.MotorChapterId", text, 1, 7, isNullValid: true);
			_motorChapterId = text;
		}
	}

	public string MotorSubId
	{
		get
		{
			return _motorSubId;
		}
		set
		{
			string text = value.SafeReplace("ZZZ", string.Empty);
			if (string.IsNullOrEmpty(text))
			{
				text = null;
			}
			Guard.AssertIsValidString("StandardVehicle.MotorSubId", text, 1, 3, isNullValid: true);
			_motorSubId = text;
		}
	}

	public string GetDescription()
	{
		return VehicleDataUtility.GetDescription(Year, MakeName ?? MakeCode, ModelName, BodyStyleName, EngineName);
	}
}
