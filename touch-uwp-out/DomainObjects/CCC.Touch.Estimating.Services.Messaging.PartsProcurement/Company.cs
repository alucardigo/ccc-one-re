using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class Company
{
	private long companyIdField;

	private bool companyIdFieldSpecified;

	private long companyExternalIdField;

	private bool companyExternalIdFieldSpecified;

	private int maxUserCountField;

	private bool maxUserCountFieldSpecified;

	private string companyCodeField;

	private string companyNameField;

	private string billingCodeField;

	public long companyId
	{
		get
		{
			return companyIdField;
		}
		set
		{
			companyIdField = value;
		}
	}

	[XmlIgnore]
	public bool companyIdSpecified
	{
		get
		{
			return companyIdFieldSpecified;
		}
		set
		{
			companyIdFieldSpecified = value;
		}
	}

	public long companyExternalId
	{
		get
		{
			return companyExternalIdField;
		}
		set
		{
			companyExternalIdField = value;
		}
	}

	[XmlIgnore]
	public bool companyExternalIdSpecified
	{
		get
		{
			return companyExternalIdFieldSpecified;
		}
		set
		{
			companyExternalIdFieldSpecified = value;
		}
	}

	public int maxUserCount
	{
		get
		{
			return maxUserCountField;
		}
		set
		{
			maxUserCountField = value;
		}
	}

	[XmlIgnore]
	public bool maxUserCountSpecified
	{
		get
		{
			return maxUserCountFieldSpecified;
		}
		set
		{
			maxUserCountFieldSpecified = value;
		}
	}

	public string companyCode
	{
		get
		{
			return companyCodeField;
		}
		set
		{
			companyCodeField = value;
		}
	}

	public string companyName
	{
		get
		{
			return companyNameField;
		}
		set
		{
			companyNameField = value;
		}
	}

	public string billingCode
	{
		get
		{
			return billingCodeField;
		}
		set
		{
			billingCodeField = value;
		}
	}
}
