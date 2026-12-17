using CCC.Touch.Framework.Diagnostics;

namespace CCC.Core.DomainObjects;

public sealed class SopItemCarrier
{
	private string _carrierCode;

	private string _carrierName;

	public string CarrierCode
	{
		get
		{
			return _carrierCode;
		}
		set
		{
			Guard.AssertIsValidString("CarrierCode", value, 1, 4);
			_carrierCode = value;
		}
	}

	public string CarrierName
	{
		get
		{
			return _carrierName;
		}
		set
		{
			_carrierName = value;
		}
	}
}
