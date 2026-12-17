using System;
using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.2152")]
[DebuggerStepThrough]
[XmlType("RoutingInfo", Namespace = "http://services.mycccportal.com/SOA/commontypes")]
public class NormalizedMessageRoutingInfo
{
	private string applicationNameField;

	private string applicationCodeField;

	private string applicationVersionField;

	private DateTime publishTimeStampField;

	private bool statusField;

	private bool statusFieldSpecified;

	private string statusDescriptionField;

	private string[] exceptionIDListField;

	[XmlElement(Order = 0)]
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

	[XmlElement(Order = 1)]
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
	public DateTime PublishTimeStamp
	{
		get
		{
			return publishTimeStampField;
		}
		set
		{
			publishTimeStampField = value;
		}
	}

	[XmlElement(Order = 4)]
	public bool Status
	{
		get
		{
			return statusField;
		}
		set
		{
			statusField = value;
		}
	}

	[XmlIgnore]
	public bool StatusSpecified
	{
		get
		{
			return statusFieldSpecified;
		}
		set
		{
			statusFieldSpecified = value;
		}
	}

	[XmlElement(Order = 5)]
	public string StatusDescription
	{
		get
		{
			return statusDescriptionField;
		}
		set
		{
			statusDescriptionField = value;
		}
	}

	[XmlArray(Order = 6)]
	[XmlArrayItem("ExceptionID", IsNullable = false)]
	public string[] ExceptionIDList
	{
		get
		{
			return exceptionIDListField;
		}
		set
		{
			exceptionIDListField = value;
		}
	}
}
