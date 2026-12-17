using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class RepairFacility
{
	private string locationNumberField;

	private string repairFacilityNameField;

	private Location repairFacilityAddressField;

	private Phone[] phoneNumbersField;

	private Company repairFacilityCompanyField;

	private long repairFacilityIDField;

	private bool repairFacilityIDFieldSpecified;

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

	public string repairFacilityName
	{
		get
		{
			return repairFacilityNameField;
		}
		set
		{
			repairFacilityNameField = value;
		}
	}

	public Location repairFacilityAddress
	{
		get
		{
			return repairFacilityAddressField;
		}
		set
		{
			repairFacilityAddressField = value;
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

	public Company repairFacilityCompany
	{
		get
		{
			return repairFacilityCompanyField;
		}
		set
		{
			repairFacilityCompanyField = value;
		}
	}

	public long repairFacilityID
	{
		get
		{
			return repairFacilityIDField;
		}
		set
		{
			repairFacilityIDField = value;
		}
	}

	[XmlIgnore]
	public bool repairFacilityIDSpecified
	{
		get
		{
			return repairFacilityIDFieldSpecified;
		}
		set
		{
			repairFacilityIDFieldSpecified = value;
		}
	}
}
