using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.648")]
[DebuggerStepThrough]
[XmlType("Appraiser", Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
public class AppraiserType
{
	private string appraiserTypeField;

	private string appraiserPRIDField;

	private string appraiserPSIDField;

	private string appraiserLOIDField;

	private string appraiserSSNField;

	private string appraiserMailboxIDField;

	[XmlElement("AppraiserType", Order = 0)]
	public string AppraiserTypeCode
	{
		get
		{
			return appraiserTypeField;
		}
		set
		{
			appraiserTypeField = value;
		}
	}

	[XmlElement(Order = 1)]
	public string AppraiserPRID
	{
		get
		{
			return appraiserPRIDField;
		}
		set
		{
			appraiserPRIDField = value;
		}
	}

	[XmlElement(Order = 2)]
	public string AppraiserPSID
	{
		get
		{
			return appraiserPSIDField;
		}
		set
		{
			appraiserPSIDField = value;
		}
	}

	[XmlElement(Order = 3)]
	public string AppraiserLOID
	{
		get
		{
			return appraiserLOIDField;
		}
		set
		{
			appraiserLOIDField = value;
		}
	}

	[XmlElement(Order = 4)]
	public string AppraiserSSN
	{
		get
		{
			return appraiserSSNField;
		}
		set
		{
			appraiserSSNField = value;
		}
	}

	[XmlElement(Order = 5)]
	public string AppraiserMailboxID
	{
		get
		{
			return appraiserMailboxIDField;
		}
		set
		{
			appraiserMailboxIDField = value;
		}
	}
}
