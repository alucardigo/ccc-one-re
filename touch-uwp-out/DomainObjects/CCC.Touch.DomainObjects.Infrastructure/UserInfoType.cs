using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("wsdl", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/IdM/user")]
[XmlRoot("UserInfo", Namespace = "http://services.mycccportal.com/IdM/user", IsNullable = false)]
public class UserInfoType
{
	public string LoginID { get; set; }

	public bool Enabled { get; set; }

	public PersonName Name { get; set; }

	public long CompanyID { get; set; }

	[XmlArrayItem(Namespace = "http://services.mycccportal.com/SOA/commontypes", IsNullable = false)]
	public Communications[] CommunicationsList { get; set; }

	public string JobTitle { get; set; }

	public ExtensionData ExtensionData { get; set; }

	[XmlAnyElement]
	public XElement[] Any { get; set; }
}
