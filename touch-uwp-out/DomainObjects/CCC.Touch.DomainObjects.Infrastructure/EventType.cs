using System;
using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.648")]
[DebuggerStepThrough]
[XmlType("Event", Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
public class EventType
{
	private string eventCodeField;

	private DateTime createDateTimeField;

	private DateTime eventDateTimeField;

	private bool eventDateTimeFieldSpecified;

	private string notesField;

	private string descriptionField;

	[XmlElement(Order = 0)]
	public string EventCode
	{
		get
		{
			return eventCodeField;
		}
		set
		{
			eventCodeField = value;
		}
	}

	[XmlElement(Order = 1)]
	public DateTime CreateDateTime
	{
		get
		{
			return createDateTimeField;
		}
		set
		{
			createDateTimeField = value;
		}
	}

	[XmlElement(Order = 2)]
	public DateTime EventDateTime
	{
		get
		{
			return eventDateTimeField;
		}
		set
		{
			eventDateTimeField = value;
		}
	}

	[XmlIgnore]
	public bool EventDateTimeSpecified
	{
		get
		{
			return eventDateTimeFieldSpecified;
		}
		set
		{
			eventDateTimeFieldSpecified = value;
		}
	}

	[XmlElement(Order = 3)]
	public string Notes
	{
		get
		{
			return notesField;
		}
		set
		{
			notesField = value;
		}
	}

	[XmlElement(Order = 4)]
	public string Description
	{
		get
		{
			return descriptionField;
		}
		set
		{
			descriptionField = value;
		}
	}
}
