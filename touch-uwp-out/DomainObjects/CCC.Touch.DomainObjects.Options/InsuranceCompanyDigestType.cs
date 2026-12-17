using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/BaseDigests")]
[XmlRoot("InsuranceCompanyDigest", Namespace = "http://services.mycccportal.com/BaseDigests", IsNullable = false)]
public class InsuranceCompanyDigestType
{
	private string vantiveCodeField;

	private string cCCCustIDField;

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

	public string CCCCustID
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
}
