using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/BaseDigests")]
[XmlRoot("ClaimOfficeDigest", Namespace = "http://services.mycccportal.com/BaseDigests", IsNullable = false)]
public class ClaimOfficeDigest
{
	private string vantiveCodeField;

	private string cCCCustIDField;

	private string mailboxIDField;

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

	public string MailboxID
	{
		get
		{
			return mailboxIDField;
		}
		set
		{
			mailboxIDField = value;
		}
	}
}
