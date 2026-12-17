using System;
using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("wsdl", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType("RoutingInfo", Namespace = "http://services.mycccportal.com/SOA/infrastructuremessage/v1")]
public class InfrastructureMessageRoutingInfo
{
	public string ApplicationName { get; set; }

	public string ApplicationCode { get; set; }

	public string ApplicationVersion { get; set; }

	public DateTime PublishTimeStamp { get; set; }

	[XmlAnyElement]
	public XElement[] Any { get; set; }
}
