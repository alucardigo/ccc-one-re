using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.VehicleOptions;

[DataContract]
public sealed class VehicleOptionSet
{
	private string _code;

	[DataMember(Name = "c")]
	public string Code
	{
		get
		{
			return _code;
		}
		set
		{
			Guard.AssertIsValidString("Code", value, 2, 2);
			_code = value;
		}
	}

	[DataMember(Name = "g")]
	public List<VehicleOptionSetGroup> OptionSetGroups { get; set; }

	[DataMember(Name = "go")]
	public List<VehicleOptionSetGroupOption> OptionSetGroupOptions { get; set; }

	public VehicleOptionSet()
	{
		OptionSetGroups = new List<VehicleOptionSetGroup>();
		OptionSetGroupOptions = new List<VehicleOptionSetGroupOption>();
	}
}
