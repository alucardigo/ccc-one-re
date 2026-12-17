using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.2152")]
[DebuggerStepThrough]
[XmlType("Payload", Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
public class NormalizedMessagePayload
{
	private byte[] dataField;

	private string referenceField;

	[XmlElement(DataType = "base64Binary", Order = 0)]
	public byte[] Data
	{
		get
		{
			return dataField;
		}
		set
		{
			dataField = value;
		}
	}

	[XmlElement(DataType = "anyURI", Order = 1)]
	public string Reference
	{
		get
		{
			return referenceField;
		}
		set
		{
			referenceField = value;
		}
	}
}
