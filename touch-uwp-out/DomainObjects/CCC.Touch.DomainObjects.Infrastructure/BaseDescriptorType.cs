using System;
using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.648")]
[DebuggerStepThrough]
[XmlType("BaseDescriptor", Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
public class BaseDescriptorType
{
	private string msgIDField;

	private string msgTypeField;

	private string msgModeField;

	private DateTime sourceTimeStampField;

	private string sourceApplicationIDField;

	private string sourceUserIDField;

	private DateTime sequenceTimeStampField;

	private bool sequenceTimeStampFieldSpecified;

	[XmlElement(Order = 0)]
	public string MsgID
	{
		get
		{
			return msgIDField;
		}
		set
		{
			msgIDField = value;
		}
	}

	[XmlElement(Order = 1)]
	public string MsgType
	{
		get
		{
			return msgTypeField;
		}
		set
		{
			msgTypeField = value;
		}
	}

	[XmlElement(Order = 2)]
	public string MsgMode
	{
		get
		{
			return msgModeField;
		}
		set
		{
			msgModeField = value;
		}
	}

	[XmlElement(Order = 3)]
	public DateTime SourceTimeStamp
	{
		get
		{
			return sourceTimeStampField;
		}
		set
		{
			sourceTimeStampField = value;
		}
	}

	[XmlElement(Order = 4)]
	public string SourceApplicationID
	{
		get
		{
			return sourceApplicationIDField;
		}
		set
		{
			sourceApplicationIDField = value;
		}
	}

	[XmlElement(Order = 5)]
	public string SourceUserID
	{
		get
		{
			return sourceUserIDField;
		}
		set
		{
			sourceUserIDField = value;
		}
	}

	[XmlElement(Order = 6)]
	public DateTime SequenceTimeStamp
	{
		get
		{
			return sequenceTimeStampField;
		}
		set
		{
			sequenceTimeStampField = value;
		}
	}

	[XmlIgnore]
	public bool SequenceTimeStampSpecified
	{
		get
		{
			return sequenceTimeStampFieldSpecified;
		}
		set
		{
			sequenceTimeStampFieldSpecified = value;
		}
	}
}
