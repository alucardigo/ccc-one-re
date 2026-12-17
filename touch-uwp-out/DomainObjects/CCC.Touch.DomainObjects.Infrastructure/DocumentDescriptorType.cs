using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.648")]
[DebuggerStepThrough]
[XmlType("DocumentDescriptor", Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
public class DocumentDescriptorType
{
	private string documentNameField;

	private string documentExtField;

	private string documentVersionField;

	private string documentFormatField;

	private int documentNumField;

	private DocumentStatus[] documentStatusListField;

	[XmlElement(Order = 0)]
	public string DocumentName
	{
		get
		{
			return documentNameField;
		}
		set
		{
			documentNameField = value;
		}
	}

	[XmlElement(Order = 1)]
	public string DocumentExt
	{
		get
		{
			return documentExtField;
		}
		set
		{
			documentExtField = value;
		}
	}

	[XmlElement(Order = 2)]
	public string DocumentVersion
	{
		get
		{
			return documentVersionField;
		}
		set
		{
			documentVersionField = value;
		}
	}

	[XmlElement(Order = 3, Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
	public string DocumentFormat
	{
		get
		{
			return documentFormatField;
		}
		set
		{
			documentFormatField = value;
		}
	}

	[XmlElement(Order = 4)]
	public int DocumentNum
	{
		get
		{
			return documentNumField;
		}
		set
		{
			documentNumField = value;
		}
	}

	[XmlArray(Order = 5)]
	[XmlArrayItem(IsNullable = false)]
	public DocumentStatus[] DocumentStatusList
	{
		get
		{
			return documentStatusListField;
		}
		set
		{
			documentStatusListField = value;
		}
	}
}
