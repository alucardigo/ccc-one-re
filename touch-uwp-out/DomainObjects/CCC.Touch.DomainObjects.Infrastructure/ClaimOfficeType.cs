using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.648")]
[DebuggerStepThrough]
[XmlType("ClaimOffice", Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
public class ClaimOfficeType
{
	private string codeField;

	private long cCCCustIDField;

	private bool cCCCustIDFieldSpecified;

	[XmlElement(Order = 0)]
	public string Code
	{
		get
		{
			return codeField;
		}
		set
		{
			codeField = value;
		}
	}

	[XmlElement(Order = 1)]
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
