using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class InterchangeDetailsType
{
	private string interchangeGroupField;

	private string interchangeNumberField;

	private string interchangeDescField;

	public string interchangeGroup
	{
		get
		{
			return interchangeGroupField;
		}
		set
		{
			interchangeGroupField = value;
		}
	}

	public string interchangeNumber
	{
		get
		{
			return interchangeNumberField;
		}
		set
		{
			interchangeNumberField = value;
		}
	}

	public string interchangeDesc
	{
		get
		{
			return interchangeDescField;
		}
		set
		{
			interchangeDescField = value;
		}
	}
}
