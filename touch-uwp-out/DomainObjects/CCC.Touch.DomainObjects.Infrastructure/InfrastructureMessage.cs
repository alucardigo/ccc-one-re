using System;
using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("wsdl", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType("InfrastructureMessageType", Namespace = "http://services.mycccportal.com/SOA/infrastructuremessage/v1")]
public class InfrastructureMessage
{
	public string MessageID { get; set; }

	public DateTime SourceTimeStamp { get; set; }

	[XmlArrayItem(IsNullable = false)]
	public InfrastructureMessageRoutingInfo[] RoutingInfoList { get; set; }

	public InfrastructureMessagePayload Payload { get; set; }

	[XmlArrayItem("Attachment", IsNullable = false)]
	public InfrastructureMessagePayload[] AttachmentList { get; set; }

	[XmlAnyElement]
	public XElement[] Any { get; set; }
}
