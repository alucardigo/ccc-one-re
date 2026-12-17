using System;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public sealed class VehicleRecallMake : ConfigurableListBase, IKeyable<string>
{
	private string _makeCode;

	private string _makeName;

	public string Code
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

	public override string Name
	{
		get
		{
			return _makeName ?? _makeCode;
		}
		set
		{
			_makeName = value;
		}
	}

	public bool IsEnabled { get; set; }

	[IgnoreDataMember]
	public string Key
	{
		get
		{
			Guard.RequireIsNotNull(Code, "MakeCode");
			return Code;
		}
	}

	public override bool Equals(object obj)
	{
		MasterCarrier masterCarrier = (MasterCarrier)obj;
		return string.Compare(Code, masterCarrier.Code, StringComparison.CurrentCultureIgnoreCase) == 0;
	}

	public override int GetHashCode()
	{
		return 17 * 31 + Code.GetHashCode();
	}
}
