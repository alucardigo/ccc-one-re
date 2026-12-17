using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.648")]
[DebuggerStepThrough]
[XmlType("NormalizedMessage", Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
public class NormalizedMessage
{
	private BaseDescriptorType baseDescriptorField;

	private NormalizedMessageRoutingInfo[] routingDescriptorField;

	private ClaimDescriptorType claimDescriptorField;

	private EventType[] eventDescriptorField;

	private EstimateDescriptorType estimateDescriptorField;

	private DocumentDescriptorType documentDescriptorField;

	private NormalizedMessagePayload payloadField;

	private NormalizedMessagePayload[] attachmentListField;

	[XmlElement(Order = 0)]
	public BaseDescriptorType BaseDescriptor
	{
		get
		{
			return baseDescriptorField;
		}
		set
		{
			baseDescriptorField = value;
		}
	}

	[XmlArray(Order = 1)]
	[XmlArrayItem(Namespace = "http://services.mycccportal.com/SOA/commontypes", IsNullable = false)]
	public NormalizedMessageRoutingInfo[] RoutingDescriptor
	{
		get
		{
			return routingDescriptorField;
		}
		set
		{
			routingDescriptorField = value;
		}
	}

	[XmlElement(Order = 2)]
	public ClaimDescriptorType ClaimDescriptor
	{
		get
		{
			return claimDescriptorField;
		}
		set
		{
			claimDescriptorField = value;
		}
	}

	[XmlArray(Order = 3)]
	[XmlArrayItem(IsNullable = false)]
	public EventType[] EventDescriptor
	{
		get
		{
			return eventDescriptorField;
		}
		set
		{
			eventDescriptorField = value;
		}
	}

	[XmlElement(Order = 4)]
	public EstimateDescriptorType EstimateDescriptor
	{
		get
		{
			return estimateDescriptorField;
		}
		set
		{
			estimateDescriptorField = value;
		}
	}

	[XmlElement(Order = 5)]
	public DocumentDescriptorType DocumentDescriptor
	{
		get
		{
			return documentDescriptorField;
		}
		set
		{
			documentDescriptorField = value;
		}
	}

	[XmlElement(Order = 6)]
	public NormalizedMessagePayload Payload
	{
		get
		{
			return payloadField;
		}
		set
		{
			payloadField = value;
		}
	}

	[XmlArray(Order = 7)]
	[XmlArrayItem("Attachment", IsNullable = false)]
	public NormalizedMessagePayload[] AttachmentList
	{
		get
		{
			return attachmentListField;
		}
		set
		{
			attachmentListField = value;
		}
	}
}
