using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.2152")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/SOA/commontypes")]
public class ExtensionData
{
	private XElement[] anyField;

	[XmlAnyElement(Order = 0)]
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
