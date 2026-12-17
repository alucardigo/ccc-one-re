using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.VehicleOptions;

[DataContract]
public sealed class VehicleOptionSetGroup
{
	private string _code;

	private string _description;

	private short _sequence;

	[DataMember(Name = "c")]
	public string Code
	{
		get
		{
			return _code;
		}
		set
		{
			Guard.AssertIsValidString("VehicleOptionSetGroup.Code", value, 2, 2);
			_code = value;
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
			Guard.AssertIsValidString("VehicleOptionSetGroup.Description", value, 1, 50);
			_description = value;
		}
	}

	[DataMember(Name = "s")]
	public short Sequence
	{
		get
		{
			return _sequence;
		}
		set
		{
			Guard.AssertRange("VehicleOptionSetGroup.Sequence", value, (short)1, short.MaxValue);
			_sequence = value;
		}
	}
}
