using System;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class StandardVehicleRegionalValue
{
	private string _code;

	private int _region1Value;

	private int _region2Value;

	private int _region3Value;

	private int _region4Value;

	private int _region5Value;

	private int _region6Value;

	private int _region7Value;

	private int _region8Value;

	private int _region9Value;

	[DataMember(Name = "c")]
	public string Code
	{
		get
		{
			return _code;
		}
		set
		{
			Guard.AssertIsValidString("RegionCode", value, 1, 4);
			_code = value;
		}
	}

	public int this[byte index]
	{
		get
		{
			return index switch
			{
				1 => Region1Value, 
				2 => Region2Value, 
				3 => Region3Value, 
				4 => Region4Value, 
				5 => Region5Value, 
				6 => Region6Value, 
				7 => Region7Value, 
				8 => Region8Value, 
				9 => Region9Value, 
				_ => throw new IndexOutOfRangeException("Index: " + index), 
			};
		}
		set
		{
			switch (index)
			{
			case 1:
				Region1Value = value;
				break;
			case 2:
				Region2Value = value;
				break;
			case 3:
				Region3Value = value;
				break;
			case 4:
				Region4Value = value;
				break;
			case 5:
				Region5Value = value;
				break;
			case 6:
				Region6Value = value;
				break;
			case 7:
				Region7Value = value;
				break;
			case 8:
				Region8Value = value;
				break;
			case 9:
				Region9Value = value;
				break;
			default:
				throw new IndexOutOfRangeException("Index: " + index);
			}
		}
	}

	[DataMember(Name = "1")]
	public int Region1Value
	{
		get
		{
			return _region1Value;
		}
		set
		{
			_region1Value = value;
		}
	}

	[DataMember(Name = "2")]
	public int Region2Value
	{
		get
		{
			return _region2Value;
		}
		set
		{
			_region2Value = value;
		}
	}

	[DataMember(Name = "3")]
	public int Region3Value
	{
		get
		{
			return _region3Value;
		}
		set
		{
			_region3Value = value;
		}
	}

	[DataMember(Name = "4")]
	public int Region4Value
	{
		get
		{
			return _region4Value;
		}
		set
		{
			_region4Value = value;
		}
	}

	[DataMember(Name = "5")]
	public int Region5Value
	{
		get
		{
			return _region5Value;
		}
		set
		{
			_region5Value = value;
		}
	}

	[DataMember(Name = "6")]
	public int Region6Value
	{
		get
		{
			return _region6Value;
		}
		set
		{
			_region6Value = value;
		}
	}

	[DataMember(Name = "7")]
	public int Region7Value
	{
		get
		{
			return _region7Value;
		}
		set
		{
			_region7Value = value;
		}
	}

	[DataMember(Name = "8")]
	public int Region8Value
	{
		get
		{
			return _region8Value;
		}
		set
		{
			_region8Value = value;
		}
	}

	[DataMember(Name = "9")]
	public int Region9Value
	{
		get
		{
			return _region9Value;
		}
		set
		{
			_region9Value = value;
		}
	}
}
