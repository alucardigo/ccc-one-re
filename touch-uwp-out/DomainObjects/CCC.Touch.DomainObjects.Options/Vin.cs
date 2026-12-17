using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
public class Vin
{
	private string vin1Field;

	private string vinMessageField;

	[XmlElement("Vin")]
	public string Vin1
	{
		get
		{
			return vin1Field;
		}
		set
		{
			vin1Field = value;
		}
	}

	public string VinMessage
	{
		get
		{
			return vinMessageField;
		}
		set
		{
			vinMessageField = value;
		}
	}
}
