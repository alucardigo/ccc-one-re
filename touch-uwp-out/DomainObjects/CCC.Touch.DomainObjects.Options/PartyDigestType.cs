using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/BaseDigests")]
[XmlRoot("SenderDigest", Namespace = "http://services.mycccportal.com/BaseDigests", IsNullable = false)]
public class PartyDigestType
{
	private PartyDigestPartyType partyTypeField;

	private bool partyTypeFieldSpecified;

	private string sSNField;

	private string mailboxIDField;

	private string locationIDField;

	public PartyDigestPartyType PartyType
	{
		get
		{
			return partyTypeField;
		}
		set
		{
			partyTypeField = value;
		}
	}

	[XmlIgnore]
	public bool PartyTypeSpecified
	{
		get
		{
			return partyTypeFieldSpecified;
		}
		set
		{
			partyTypeFieldSpecified = value;
		}
	}

	public string SSN
	{
		get
		{
			return sSNField;
		}
		set
		{
			sSNField = value;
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

	public string LocationID
	{
		get
		{
			return locationIDField;
		}
		set
		{
			locationIDField = value;
		}
	}
}
