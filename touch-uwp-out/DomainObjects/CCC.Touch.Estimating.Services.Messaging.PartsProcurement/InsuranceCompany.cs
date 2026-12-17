using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class InsuranceCompany
{
	private string vantiveCodeField;

	private string insuranceCompanyNameField;

	private long cCCCustIDField;

	private bool cCCCustIDFieldSpecified;

	public string VantiveCode
	{
		get
		{
			return vantiveCodeField;
		}
		set
		{
			vantiveCodeField = value;
		}
	}

	public string insuranceCompanyName
	{
		get
		{
			return insuranceCompanyNameField;
		}
		set
		{
			insuranceCompanyNameField = value;
		}
	}

	public long CCCCustID
	{
		get
		{
			return cCCCustIDField;
		}
		set
		{
			cCCCustIDField = value;
		}
	}

	[XmlIgnore]
	public bool CCCCustIDSpecified
	{
		get
		{
			return cCCCustIDFieldSpecified;
		}
		set
		{
			cCCCustIDFieldSpecified = value;
		}
	}
}
