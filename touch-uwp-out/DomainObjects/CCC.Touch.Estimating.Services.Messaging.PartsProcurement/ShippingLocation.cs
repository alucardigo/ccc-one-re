using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class ShippingLocation
{
	private string locationIdField;

	private string locationNameField;

	private Location addressField;

	private Phone[] phoneNumbersField;

	private ShippingLocationType locationTypeField;

	private bool locationTypeFieldSpecified;

	private PersonName contactPersonField;

	public string locationId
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

	public ShippingLocationType locationType
	{
		get
		{
			return locationTypeField;
		}
		set
		{
			locationTypeField = value;
		}
	}

	[XmlIgnore]
	public bool locationTypeSpecified
	{
		get
		{
			return locationTypeFieldSpecified;
		}
		set
		{
			locationTypeFieldSpecified = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public PersonName contactPerson
	{
		get
		{
			return contactPersonField;
		}
		set
		{
			contactPersonField = value;
		}
	}
}
