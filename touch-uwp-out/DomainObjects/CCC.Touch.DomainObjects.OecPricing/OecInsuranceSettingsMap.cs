using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.OecPricing;

[DataContract]
public class OecInsuranceSettingsMap
{
	private string _routingCompanyCode;

	private OecInsuranceSettings _oecInsuranceSettings;

	[DataMember(Name = "r")]
	public string RoutingCompanyCode
	{
		get
		{
			return _routingCompanyCode;
		}
		set
		{
			Guard.AssertIsValidString("OecInsuranceSettingsMap.RoutingCompanyCode", value, 1, 4);
			_routingCompanyCode = value;
		}
	}

	[DataMember(Name = "ois")]
	public OecInsuranceSettings OecInsuranceSettings
	{
		get
		{
			return _oecInsuranceSettings;
		}
		set
		{
			_oecInsuranceSettings = value;
		}
	}
}
