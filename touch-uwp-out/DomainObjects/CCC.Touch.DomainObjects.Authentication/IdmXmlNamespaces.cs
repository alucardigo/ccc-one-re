using System.Xml.Linq;

namespace CCC.Touch.DomainObjects.Authentication;

public class IdmXmlNamespaces
{
	public const string EmptyUri = "";

	public const string LogonUri = "http://services.mycccportal.com/IdM/logon";

	public const string UserUri = "http://services.mycccportal.com/IdM/user";

	public const string CompanyUri = "http://services.mycccportal.com/IdM/company";

	public const string EntitlementUri = "http://services.mycccportal.com/IdM/entitlement";

	public const string LocationUri = "http://services.mycccportal.com/IdM/location";

	public static readonly XNamespace Empty = XNamespace.Get("");

	public static readonly XNamespace Logon = XNamespace.Get("http://services.mycccportal.com/IdM/logon");

	public static readonly XNamespace User = XNamespace.Get("http://services.mycccportal.com/IdM/user");

	public static readonly XNamespace Entitlement = XNamespace.Get("http://services.mycccportal.com/IdM/entitlement");

	public static readonly XNamespace Company = XNamespace.Get("http://services.mycccportal.com/IdM/company");

	public static readonly XNamespace Location = XNamespace.Get("http://services.mycccportal.com/IdM/location");
}
