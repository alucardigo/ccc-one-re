using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class PartWarranty
{
	private string warrantyTypeField;

	private string warrantyLengthField;

	private string warrantyDescField;

	private decimal warrantyPriceField;

	private bool warrantyPriceFieldSpecified;

	public string warrantyType
	{
		get
		{
			return warrantyTypeField;
		}
		set
		{
			warrantyTypeField = value;
		}
	}

	public string warrantyLength
	{
		get
		{
			return warrantyLengthField;
		}
		set
		{
			warrantyLengthField = value;
		}
	}

	public string warrantyDesc
	{
		get
		{
			return warrantyDescField;
		}
		set
		{
			warrantyDescField = value;
		}
	}

	public decimal warrantyPrice
	{
		get
		{
			return warrantyPriceField;
		}
		set
		{
			warrantyPriceField = value;
		}
	}

	[XmlIgnore]
	public bool warrantyPriceSpecified
	{
		get
		{
			return warrantyPriceFieldSpecified;
		}
		set
		{
			warrantyPriceFieldSpecified = value;
		}
	}
}
