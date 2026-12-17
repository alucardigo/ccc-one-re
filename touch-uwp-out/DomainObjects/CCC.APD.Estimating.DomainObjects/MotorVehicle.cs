using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public class MotorVehicle
{
	private string _makeCode;

	private string _modelCode;

	private string _bodyStyleCode;

	private string _engineCode;

	private string _modelCodeMap;

	private string _engineCodeMap;

	private byte _partMakeFlags;

	private int _partModelFlags;

	private short _partEngineFlags;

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
			Guard.AssertIsValidString("ModelCode", value, 3, 4);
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
			Guard.AssertIsValidString("BodyStyleCode", value, 1, 1);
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
			Guard.AssertIsValidString("EngineCode", value, 2, 4);
			_engineCode = value;
		}
	}

	[DataMember(Name = "mc")]
	public string ModelCodeMap
	{
		get
		{
			return _modelCodeMap;
		}
		set
		{
			Guard.AssertIsValidString("ModelCodeMap", value);
			_modelCodeMap = value;
		}
	}

	[DataMember(Name = "ec")]
	public string EngineCodeMap
	{
		get
		{
			return _engineCodeMap;
		}
		set
		{
			Guard.AssertIsValidString("EngineCodeMap", value);
			_engineCodeMap = value;
		}
	}

	[DataMember(Name = "maf")]
	public byte PartMakeFlags
	{
		get
		{
			return _partMakeFlags;
		}
		set
		{
			Guard.AssertRange("PartMakeFlags", value, (byte)2, (byte)8);
			_partMakeFlags = value;
		}
	}

	[DataMember(Name = "mof")]
	public int PartModelFlags
	{
		get
		{
			return _partModelFlags;
		}
		set
		{
			Guard.AssertRange("PartModelFlags", value, 2, 134217726);
			_partModelFlags = value;
		}
	}

	[DataMember(Name = "ef")]
	public short PartEngineFlags
	{
		get
		{
			return _partEngineFlags;
		}
		set
		{
			Guard.AssertRange("PartEngineFlags", value, (short)2, (short)1468);
			_partEngineFlags = value;
		}
	}
}
