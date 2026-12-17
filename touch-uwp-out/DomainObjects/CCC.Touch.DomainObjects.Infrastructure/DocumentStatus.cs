using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.648")]
[DebuggerStepThrough]
[XmlType("DocumentStatus", Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
public class DocumentStatus
{
	private string documentStatusCodeField;

	private string documentStatusTypeCodeField;

	[XmlElement(Order = 0)]
	public string DocumentStatusCode
	{
		get
		{
			return documentStatusCodeField;
		}
		set
		{
			documentStatusCodeField = value;
		}
	}

	[XmlElement(Order = 1)]
	public string DocumentStatusTypeCode
	{
		get
		{
			return documentStatusTypeCodeField;
		}
		set
		{
			documentStatusTypeCodeField = value;
		}
	}
}
