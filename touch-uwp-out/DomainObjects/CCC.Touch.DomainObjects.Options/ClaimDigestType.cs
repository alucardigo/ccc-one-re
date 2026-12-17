using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/BaseDigests")]
[XmlRoot("ClaimDigest", Namespace = "http://services.mycccportal.com/BaseDigests", IsNullable = false)]
public class ClaimDigestType
{
	private string claimReferenceIDField;

	private string clientFileIDField;

	private InsuranceCompanyDigestType insuranceCompanyDigestField;

	private ClaimOfficeDigest claimOfficeDigestField;

	public string ClaimReferenceID
	{
		get
		{
			return claimReferenceIDField;
		}
		set
		{
			claimReferenceIDField = value;
		}
	}

	public string ClientFileID
	{
		get
		{
			return clientFileIDField;
		}
		set
		{
			clientFileIDField = value;
		}
	}

	public InsuranceCompanyDigestType InsuranceCompanyDigest
	{
		get
		{
			return insuranceCompanyDigestField;
		}
		set
		{
			insuranceCompanyDigestField = value;
		}
	}

	public ClaimOfficeDigest ClaimOfficeDigest
	{
		get
		{
			return claimOfficeDigestField;
		}
		set
		{
			claimOfficeDigestField = value;
		}
	}
}
