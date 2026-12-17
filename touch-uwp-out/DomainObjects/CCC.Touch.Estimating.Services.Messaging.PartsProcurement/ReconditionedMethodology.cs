using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class ReconditionedMethodology
{
	private int? valueField;

	private bool valueFieldSpecified;

	[XmlElement(IsNullable = true)]
	public int? value
	{
		get
		{
			return valueField;
		}
		set
		{
			valueField = value;
		}
	}

	[XmlIgnore]
	public bool valueSpecified
	{
		get
		{
			return valueFieldSpecified;
		}
		set
		{
			valueFieldSpecified = value;
		}
	}
}
