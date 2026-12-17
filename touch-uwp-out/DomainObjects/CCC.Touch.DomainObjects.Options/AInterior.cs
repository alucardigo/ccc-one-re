using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
[XmlRoot(Namespace = "http://www.cccis.com/Pathways/Workfile", IsNullable = false)]
public class AInterior : Purchasable
{
	private AInteriorInteriorType interiorTypeField;

	private bool interiorTypeFieldSpecified;

	public AInteriorInteriorType InteriorType
	{
		get
		{
			return interiorTypeField;
		}
		set
		{
			interiorTypeField = value;
		}
	}

	[XmlIgnore]
	public bool InteriorTypeSpecified
	{
		get
		{
			return interiorTypeFieldSpecified;
		}
		set
		{
			interiorTypeFieldSpecified = value;
		}
	}
}
