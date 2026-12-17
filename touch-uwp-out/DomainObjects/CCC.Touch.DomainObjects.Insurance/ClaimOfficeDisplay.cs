using System;

namespace CCC.Touch.DomainObjects.Insurance;

public class ClaimOfficeDisplay
{
	public string Code { get; set; }

	public string Name { get; set; }

	public string CarrierCode { get; set; }

	public ClaimOfficeDisplay()
	{
	}

	public ClaimOfficeDisplay(string code, string name, string carrierCode)
	{
		Code = code;
		Name = name;
		CarrierCode = carrierCode;
	}

	public override bool Equals(object obj)
	{
		ClaimOfficeDisplay claimOfficeDisplay = (ClaimOfficeDisplay)obj;
		if (string.Compare(Code, claimOfficeDisplay.Code, StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return string.Compare(CarrierCode, claimOfficeDisplay.CarrierCode, StringComparison.CurrentCultureIgnoreCase) == 0;
		}
		return false;
	}

	public override int GetHashCode()
	{
		return (17 * 31 + (Code ?? string.Empty).GetHashCode()) * 31 + (CarrierCode ?? string.Empty).GetHashCode();
	}
}
