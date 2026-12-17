using System.Xml.Linq;

namespace CCC.Touch.DomainObjects.PathwaysXml;

public static class PathwaysXmlNamespaces
{
	public const string WorkfileUri = "http://www.cccis.com/Pathways/Workfile";

	public const string CommonTypeUri = "http://www.cccis.com/Pathways/CommonType";

	public const string XmlSchemaInstanceUri = "http://www.w3.org/2001/XMLSchema-instance";

	public static readonly XNamespace Workfile = XNamespace.Get("http://www.cccis.com/Pathways/Workfile");

	public static readonly XNamespace CommonType = XNamespace.Get("http://www.cccis.com/Pathways/CommonType");

	public static readonly XNamespace XmlSchemaInstance = XNamespace.Get("http://www.w3.org/2001/XMLSchema-instance");

	public static XName WorkfileNamespace = "xmlns";

	public static XName CommonTypeNamespace = XNamespace.Xmlns + "pct";

	public static XName XmlSchemaInstanceNamespace = XNamespace.Xmlns + "xsi";

	public static XName WorkfileTypettributeName = XmlSchemaInstance + "type";

	public const string WorkfileTypettributeValue = "RFWorkfile";
}
