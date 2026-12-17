using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorCode
{
	private string _type;

	private string _id;

	private string _description;

	private string _map;

	private int? _compressMap;

	[DataMember(Name = "t")]
	public string Type
	{
		get
		{
			return _type;
		}
		set
		{
			Guard.AssertIsValidString("Type", value, 1, 1);
			_type = value;
		}
	}

	[DataMember(Name = "id")]
	public string ID
	{
		get
		{
			return _id;
		}
		set
		{
			Guard.AssertIsValidString("ID", value, 1, 7);
			_id = value;
		}
	}

	[DataMember(Name = "d")]
	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			Guard.AssertIsValidString("Description", value, 1, 52);
			_description = value;
		}
	}

	[DataMember(Name = "m")]
	public string Map
	{
		get
		{
			return _map;
		}
		set
		{
			Guard.AssertIsValidString("Map", value, 1, 26, isNullValid: true);
			_map = value;
		}
	}

	[DataMember(Name = "cm")]
	public int? CompressMap
	{
		get
		{
			return _compressMap;
		}
		set
		{
			_compressMap = value;
		}
	}
}
