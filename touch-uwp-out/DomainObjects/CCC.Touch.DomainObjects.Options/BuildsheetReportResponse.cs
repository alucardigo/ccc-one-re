using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(AnonymousType = true, Namespace = "com.cccis.oem.dataobject")]
[XmlRoot("OemOptionsResponse", Namespace = "com.cccis.oem.dataobject", IsNullable = false)]
public class BuildsheetReportResponse
{
	private string vinField;

	private BuildsheetOptionType[] optionsField;

	public string Vin
	{
		get
		{
			return vinField;
		}
		set
		{
			vinField = value;
		}
	}

	[XmlArrayItem("Option", IsNullable = false)]
	public BuildsheetOptionType[] Options
	{
		get
		{
			return optionsField;
		}
		set
		{
			optionsField = value;
		}
	}
}
