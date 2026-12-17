using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Insurance;

public class InsuranceContactData
{
	public readonly InsuranceContactDataPolicy Policy = new InsuranceContactDataPolicy();

	private string _carrierName;

	public ContactType Type { get; set; }

	public string CarrierCode { get; set; }

	public string CarrierName
	{
		get
		{
			return _carrierName;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("CarrierName", text, 0, 100, isNullValid: true);
			_carrierName = text;
		}
	}
}
