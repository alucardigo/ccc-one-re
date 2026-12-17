using System.Xml.Linq;

namespace CCC.Touch.DomainObjects.SoaComms;

public class SoaCommsNamespaces
{
	public const string CommonTypeUri = "http://services.mycccportal.com/SOA/commontypes";

	public static readonly XNamespace CommonType = XNamespace.Get("http://services.mycccportal.com/SOA/commontypes");
}
