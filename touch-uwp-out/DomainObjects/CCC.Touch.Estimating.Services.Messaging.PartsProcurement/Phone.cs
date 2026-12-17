using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class Phone
{
	private long phoneIdField;

	private bool phoneIdFieldSpecified;

	private PhoneTypes phoneTypeField;

	private bool phoneTypeFieldSpecified;

	private string phoneNumberField;

	private string phoneExtensionField;

	public long phoneId
	{
		get
		{
			return phoneIdField;
		}
		set
		{
			phoneIdField = value;
		}
	}

	[XmlIgnore]
	public bool phoneIdSpecified
	{
		get
		{
			return phoneIdFieldSpecified;
		}
		set
		{
			phoneIdFieldSpecified = value;
		}
	}

	public PhoneTypes phoneType
	{
		get
		{
			return phoneTypeField;
		}
		set
		{
			phoneTypeField = value;
		}
	}

	[XmlIgnore]
	public bool phoneTypeSpecified
	{
		get
		{
			return phoneTypeFieldSpecified;
		}
		set
		{
			phoneTypeFieldSpecified = value;
		}
	}

	public string phoneNumber
	{
		get
		{
			return phoneNumberField;
		}
		set
		{
			phoneNumberField = value;
		}
	}

	public string phoneExtension
	{
		get
		{
			return phoneExtensionField;
		}
		set
		{
			phoneExtensionField = value;
		}
	}
}
