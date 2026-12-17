using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class EstimateDetails
{
	private string estimatorFirstNameField;

	private string estimatorLastNameField;

	private string estimatorPhoneField;

	private string estimateTypeField;

	private string estimateVersionField;

	private string eMailAddressField;

	public string estimatorFirstName
	{
		get
		{
			return estimatorFirstNameField;
		}
		set
		{
			estimatorFirstNameField = value;
		}
	}

	public string estimatorLastName
	{
		get
		{
			return estimatorLastNameField;
		}
		set
		{
			estimatorLastNameField = value;
		}
	}

	public string estimatorPhone
	{
		get
		{
			return estimatorPhoneField;
		}
		set
		{
			estimatorPhoneField = value;
		}
	}

	public string estimateType
	{
		get
		{
			return estimateTypeField;
		}
		set
		{
			estimateTypeField = value;
		}
	}

	public string estimateVersion
	{
		get
		{
			return estimateVersionField;
		}
		set
		{
			estimateVersionField = value;
		}
	}

	public string eMailAddress
	{
		get
		{
			return eMailAddressField;
		}
		set
		{
			eMailAddressField = value;
		}
	}
}
