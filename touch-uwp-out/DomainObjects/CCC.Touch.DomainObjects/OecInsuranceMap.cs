using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class OecInsuranceMap
{
	private string _routingCompanyCode;

	private string _oecInsuranceCompanyCode;

	private string _manufacturer;

	[DataMember(Name = "r")]
	public string RoutingCompanyCode
	{
		get
		{
			return _routingCompanyCode;
		}
		set
		{
			Guard.AssertIsValidString("OecInsuranceMap.RoutingCompanyCode", value, 1, 4);
			_routingCompanyCode = value;
		}
	}

	[DataMember(Name = "m")]
	public string Manufacturer
	{
		get
		{
			return _manufacturer;
		}
		set
		{
			Guard.AssertIsValidString("OecInsuranceMap.Manufacturer", value, 1, 50);
			_manufacturer = value;
		}
	}

	[DataMember(Name = "o")]
	public string OecInsuranceCompanyCode
	{
		get
		{
			return _oecInsuranceCompanyCode;
		}
		set
		{
			Guard.AssertIsValidString("OecInsuranceMap.OecInsuranceCompanyCode", value, 1, 10);
			_oecInsuranceCompanyCode = value;
		}
	}
}
