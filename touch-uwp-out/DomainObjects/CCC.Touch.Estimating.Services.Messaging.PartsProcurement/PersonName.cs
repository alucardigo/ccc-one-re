using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class PersonName
{
	private string firstNameField;

	private string lastNameField;

	private string middleNameField;

	private string titleField;

	[XmlElement(IsNullable = true)]
	public string firstName
	{
		get
		{
			return firstNameField;
		}
		set
		{
			firstNameField = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public string lastName
	{
		get
		{
			return lastNameField;
		}
		set
		{
			lastNameField = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public string middleName
	{
		get
		{
			return middleNameField;
		}
		set
		{
			middleNameField = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public string title
	{
		get
		{
			return titleField;
		}
		set
		{
			titleField = value;
		}
	}
}
