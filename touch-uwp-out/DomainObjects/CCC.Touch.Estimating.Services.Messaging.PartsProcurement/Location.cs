using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class Location
{
	private string streetAddressField;

	private string streetAddress2Field;

	private string cityField;

	private string countyField;

	private string stateCodeField;

	private string zipField;

	private string countryCodeField;

	private string webAddressField;

	private string primaryEmailField;

	public string streetAddress
	{
		get
		{
			return streetAddressField;
		}
		set
		{
			streetAddressField = value;
		}
	}

	public string streetAddress2
	{
		get
		{
			return streetAddress2Field;
		}
		set
		{
			streetAddress2Field = value;
		}
	}

	public string city
	{
		get
		{
			return cityField;
		}
		set
		{
			cityField = value;
		}
	}

	public string county
	{
		get
		{
			return countyField;
		}
		set
		{
			countyField = value;
		}
	}

	public string stateCode
	{
		get
		{
			return stateCodeField;
		}
		set
		{
			stateCodeField = value;
		}
	}

	public string zip
	{
		get
		{
			return zipField;
		}
		set
		{
			zipField = value;
		}
	}

	public string countryCode
	{
		get
		{
			return countryCodeField;
		}
		set
		{
			countryCodeField = value;
		}
	}

	public string webAddress
	{
		get
		{
			return webAddressField;
		}
		set
		{
			webAddressField = value;
		}
	}

	public string primaryEmail
	{
		get
		{
			return primaryEmailField;
		}
		set
		{
			primaryEmailField = value;
		}
	}
}
