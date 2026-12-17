using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[XmlInclude(typeof(ARestorePrice))]
[XmlInclude(typeof(Purchasable))]
[XmlInclude(typeof(AFOption))]
[XmlInclude(typeof(AInterior))]
[XmlInclude(typeof(APaint))]
[XmlInclude(typeof(ATires))]
[XmlInclude(typeof(AEngine))]
[XmlInclude(typeof(ATransmission))]
[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
[XmlRoot(Namespace = "http://www.cccis.com/Pathways/Workfile", IsNullable = false)]
public class Refurb
{
	private string codeField;

	private string categoryField;

	public string Code
	{
		get
		{
			return codeField;
		}
		set
		{
			codeField = value;
		}
	}

	public string Category
	{
		get
		{
			return categoryField;
		}
		set
		{
			categoryField = value;
		}
	}
}
