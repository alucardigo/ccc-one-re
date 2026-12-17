using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.VehicleOptions;

[DataContract]
public class VehicleOptionSetGroupOption
{
	private string _groupCode;

	private string _optionCode;

	private string _optionDisplayString;

	private string _optionDescription;

	private byte _sequence;

	private string _relatedOptionCodes;

	private string _exclusiveGroupingIDs;

	[DataMember(Name = "gc")]
	public string GroupCode
	{
		get
		{
			return _groupCode;
		}
		set
		{
			Guard.AssertIsValidString("VehicleOptionSetGroupOption.GroupCode", value, 2, 2);
			_groupCode = value;
		}
	}

	[DataMember(Name = "oc")]
	public string OptionCode
	{
		get
		{
			return _optionCode;
		}
		set
		{
			Guard.AssertIsValidString("VehicleOptionSetGroupOption.OptionCode", value, 2, 2);
			_optionCode = value;
		}
	}

	[DataMember(Name = "ds")]
	public string OptionDisplayString
	{
		get
		{
			return _optionDisplayString;
		}
		set
		{
			Guard.AssertIsValidString("VehicleOptionSetGroupOption.OptionDisplayString", value, 1, 50);
			_optionDisplayString = value;
		}
	}

	[DataMember(Name = "d")]
	public string OptionDescription
	{
		get
		{
			return _optionDescription;
		}
		set
		{
			Guard.AssertIsValidString("VehicleOptionSetGroupOption.OptionDescription", value, 0, 1000, isNullValid: true);
			_optionDescription = value;
		}
	}

	[DataMember(Name = "s")]
	public byte Sequence
	{
		get
		{
			return _sequence;
		}
		set
		{
			Guard.AssertRange("VehicleOptionSetGroupOption.Sequence", value, (byte)1, byte.MaxValue);
			_sequence = value;
		}
	}

	[DataMember(Name = "r")]
	public string RelatedOptionCodes
	{
		get
		{
			return _relatedOptionCodes;
		}
		set
		{
			Guard.AssertIsValidString("VehicleOptionSetGroupOption.RelatedOptionCodes", value, 1, null, isNullValid: true);
			_relatedOptionCodes = value;
		}
	}

	[DataMember(Name = "e")]
	public string ExclusiveGroupingIDs
	{
		get
		{
			return _exclusiveGroupingIDs;
		}
		set
		{
			Guard.AssertIsValidString("VehicleOptionSetGroupOption.ExclusiveGroupingIDs", value, 1, null, isNullValid: true);
			_exclusiveGroupingIDs = value;
		}
	}
}
