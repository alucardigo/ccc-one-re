using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(AnonymousType = true, Namespace = "http://services.mycccportal.com/procurement/common")]
[XmlRoot(Namespace = "http://services.mycccportal.com/procurement/common", IsNullable = false)]
public class SupplierDetails
{
	private Company companyInfoField;

	private bool isPrimaryLocationField;

	private long locationIdField;

	private bool locationIdFieldSpecified;

	private string locationNumberField;

	private string locationNameField;

	private Location addressField;

	private Phone[] phoneNumbersField;

	private SupplierSpecificDetails additionalDetailsField;

	public Company companyInfo
	{
		get
		{
			return companyInfoField;
		}
		set
		{
			companyInfoField = value;
		}
	}

	public bool isPrimaryLocation
	{
		get
		{
			return isPrimaryLocationField;
		}
		set
		{
			isPrimaryLocationField = value;
		}
	}

	public long locationId
	{
		get
		{
			return locationIdField;
		}
		set
		{
			locationIdField = value;
		}
	}

	[XmlIgnore]
	public bool locationIdSpecified
	{
		get
		{
			return locationIdFieldSpecified;
		}
		set
		{
			locationIdFieldSpecified = value;
		}
	}

	public string locationNumber
	{
		get
		{
			return locationNumberField;
		}
		set
		{
			locationNumberField = value;
		}
	}

	public string locationName
	{
		get
		{
			return locationNameField;
		}
		set
		{
			locationNameField = value;
		}
	}

	public Location address
	{
		get
		{
			return addressField;
		}
		set
		{
			addressField = value;
		}
	}

	[XmlElement("phoneNumbers")]
	public Phone[] phoneNumbers
	{
		get
		{
			return phoneNumbersField;
		}
		set
		{
			phoneNumbersField = value;
		}
	}

	public SupplierSpecificDetails additionalDetails
	{
		get
		{
			return additionalDetailsField;
		}
		set
		{
			additionalDetailsField = value;
		}
	}

	public SupplierDetails()
	{
		isPrimaryLocationField = false;
	}
}
