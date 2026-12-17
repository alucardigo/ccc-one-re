using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
[XmlRoot(Namespace = "http://services.mycccportal.com/procurement/common", IsNullable = false)]
public class PartType
{
	private int partTypeIdField;

	private string cicaeCodeField;

	private string partNameField;

	public int partTypeId
	{
		get
		{
			return partTypeIdField;
		}
		set
		{
			partTypeIdField = value;
		}
	}

	public string cicaeCode
	{
		get
		{
			return cicaeCodeField;
		}
		set
		{
			cicaeCodeField = value;
		}
	}

	public string partName
	{
		get
		{
			return partNameField;
		}
		set
		{
			partNameField = value;
		}
	}
}
