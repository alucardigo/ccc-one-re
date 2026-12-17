using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
[XmlRoot(Namespace = "http://www.cccis.com/Pathways/Workfile", IsNullable = false)]
public class APaint : Purchasable
{
	private APaintPaintType paintTypeField;

	private bool paintTypeFieldSpecified;

	public APaintPaintType PaintType
	{
		get
		{
			return paintTypeField;
		}
		set
		{
			paintTypeField = value;
		}
	}

	[XmlIgnore]
	public bool PaintTypeSpecified
	{
		get
		{
			return paintTypeFieldSpecified;
		}
		set
		{
			paintTypeFieldSpecified = value;
		}
	}
}
