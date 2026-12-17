using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class StandardVehicleEngineVinMap
{
	private short _year;

	private string _makeCode;

	private string _modelCode;

	private string _modelNumber;

	private byte _vinIndex;

	private string _vinIndexValue;

	private string _engineCode;

	[DataMember(Name = "vy")]
	public short Year
	{
		get
		{
			return _year;
		}
		set
		{
			Guard.AssertRange("VehicleYear", value, (short)1950, (short)2050);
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
			Guard.AssertIsValidString("MakeCode", value, 1, 4);
			_makeCode = value;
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
			Guard.AssertIsValidString("ModelCode", value, 3, 3);
			_modelCode = value;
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
			Guard.AssertIsValidString("ModelNumber", value, 0, 6, isNullValid: true);
			_modelNumber = value;
		}
	}

	[DataMember(Name = "i")]
	public byte VinIndex
	{
		get
		{
			return _vinIndex;
		}
		set
		{
			Guard.AssertRange("VinIndex", value, (byte)1, (byte)17);
			_vinIndex = value;
		}
	}

	[DataMember(Name = "v")]
	public string VinIndexValue
	{
		get
		{
			return _vinIndexValue;
		}
		set
		{
			Guard.AssertIsValidString("VinIndexValue", value, 1, 1);
			_vinIndexValue = value;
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
			Guard.AssertIsValidString("EngineCode", value, 2, 2);
			_engineCode = value;
		}
	}
}
