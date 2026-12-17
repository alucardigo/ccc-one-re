using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "4.0.30319.17929")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/IdM/logon")]
public class LogonRequestType
{
	private string applicationCodeField;

	private string applicationNameField;

	private string applicationVersionField;

	private ExtensionData extensionDataField;

	private XElement[] anyField;

	[XmlElement(Order = 0)]
	public string ApplicationCode
	{
		get
		{
			return applicationCodeField;
		}
		set
		{
			applicationCodeField = value;
		}
	}

	[XmlElement(Order = 1)]
	public string ApplicationName
	{
		get
		{
			return applicationNameField;
		}
		set
		{
			applicationNameField = value;
		}
	}

	[XmlElement(Order = 2)]
	public string ApplicationVersion
	{
		get
		{
			return applicationVersionField;
		}
		set
		{
			applicationVersionField = value;
		}
	}

	[XmlElement(Order = 3)]
	public ExtensionData ExtensionData
	{
		get
		{
			return extensionDataField;
		}
		set
		{
			extensionDataField = value;
		}
	}

	[XmlElement(Order = 4)]
	public XElement[] Any
	{
		get
		{
			return anyField;
		}
		set
		{
			anyField = value;
		}
	}
}
