using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("wsdl", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/IdM/company")]
[XmlRoot("CompanyInfo", Namespace = "http://services.mycccportal.com/IdM/company", IsNullable = false)]
public class CompanyInfoType
{
	public string Name { get; set; }

	public string TypeOf { get; set; }

	public long ID { get; set; }

	[XmlArrayItem(Namespace = "http://services.mycccportal.com/SOA/commontypes", IsNullable = false)]
	public IDInfo[] SecondaryIDList { get; set; }

	[XmlArrayItem(Namespace = "http://services.mycccportal.com/SOA/commontypes", IsNullable = false)]
	public Communications[] CommunicationsList { get; set; }

	public int ContractedUsers { get; set; }

	public int RemainingUsers { get; set; }

	[XmlArrayItem("Entitlement", Namespace = "http://services.mycccportal.com/IdM/entitlement", IsNullable = false)]
	public EntitlementType[] ApplicationEntitlementList { get; set; }

	[XmlArrayItem("Entitlement", Namespace = "http://services.mycccportal.com/IdM/entitlement", IsNullable = false)]
	public EntitlementType[] EntitlementList { get; set; }

	public ExtensionData ExtensionData { get; set; }

	[XmlAnyElement]
	public XElement[] Any { get; set; }
}
