using CCC.Touch.Framework.Diagnostics;

namespace CCC.Core.DomainObjects;

public sealed class SopRegionState
{
	private string _stateCode;

	public string StateCode
	{
		get
		{
			return _stateCode;
		}
		set
		{
			Guard.AssertIsValidString("SopRegionStateCode", value, 2, 2);
			_stateCode = value;
		}
	}

	public string StateName { get; set; }
}
