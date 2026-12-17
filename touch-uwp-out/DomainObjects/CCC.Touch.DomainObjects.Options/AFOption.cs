using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
[XmlRoot(Namespace = "http://www.cccis.com/Pathways/Workfile", IsNullable = false)]
public class AFOption : Purchasable
{
	private string aFOption1Field;

	[XmlElement("AFOption")]
	public string AFOption1
	{
		get
		{
			return aFOption1Field;
		}
		set
		{
			aFOption1Field = value;
		}
	}
}
