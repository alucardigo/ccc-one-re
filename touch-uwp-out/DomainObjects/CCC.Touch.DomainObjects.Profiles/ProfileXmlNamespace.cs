using System.Xml.Linq;

namespace CCC.Touch.DomainObjects.Profiles;

public class ProfileXmlNamespace
{
	public const string ProfileComponentUri = "http://www.cccis.com/CCCONE/ProfileComponent";

	public const string ProfileUri = "http://www.cccis.com/CCCONE/Profile";

	public const string WorkfileUri = "http://www.cccis.com/Pathways/Workfile";

	public static readonly XNamespace ProfileComponent = XNamespace.Get("http://www.cccis.com/CCCONE/ProfileComponent");

	public static readonly XNamespace Profile = XNamespace.Get("http://www.cccis.com/CCCONE/Profile");

	public static readonly XNamespace Workfile = XNamespace.Get("http://www.cccis.com/Pathways/Workfile");
}
