using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class OwnerDetailsType
{
	private string ownerFstNmField;

	private string ownerLastNmField;

	private string ownerCompanyNmField;

	private Location ownerAddressField;

	private Phone[] ownerPhonesField;

	public string ownerFstNm
	{
		get
		{
			return ownerFstNmField;
		}
		set
		{
			ownerFstNmField = value;
		}
	}

	public string ownerLastNm
	{
		get
		{
			return ownerLastNmField;
		}
		set
		{
			ownerLastNmField = value;
		}
	}

	public string ownerCompanyNm
	{
		get
		{
			return ownerCompanyNmField;
		}
		set
		{
			ownerCompanyNmField = value;
		}
	}

	public Location ownerAddress
	{
		get
		{
			return ownerAddressField;
		}
		set
		{
			ownerAddressField = value;
		}
	}

	[XmlElement("ownerPhones")]
	public Phone[] ownerPhones
	{
		get
		{
			return ownerPhonesField;
		}
		set
		{
			ownerPhonesField = value;
		}
	}
}
