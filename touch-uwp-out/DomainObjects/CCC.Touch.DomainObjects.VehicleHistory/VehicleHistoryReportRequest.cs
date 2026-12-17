using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.VehicleHistory;

[GeneratedCode("xsd", "2.0.50727.42")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/vinreportwebservice/xsd")]
[XmlRoot("ReportRequest", Namespace = "http://www.cccis.com/vinreportwebservice/xsd", IsNullable = false)]
public class VehicleHistoryReportRequest
{
	private string companyCodeField;

	private string otherCompanyCodeField;

	private string vINField;

	private string ssnField;

	private string appraiserIDField;

	private string claimNumberField;

	private long transIDField;

	private bool transIDFieldSpecified;

	private string clientIdentifierField;

	private string appIDField;

	private string addToCFField;

	public string CompanyCode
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

	public string OtherCompanyCode
	{
		get
		{
			return otherCompanyCodeField;
		}
		set
		{
			otherCompanyCodeField = value;
		}
	}

	public string VIN
	{
		get
		{
			return vINField;
		}
		set
		{
			vINField = value;
		}
	}

	public string ssn
	{
		get
		{
			return ssnField;
		}
		set
		{
			ssnField = value;
		}
	}

	public string AppraiserID
	{
		get
		{
			return appraiserIDField;
		}
		set
		{
			appraiserIDField = value;
		}
	}

	public string ClaimNumber
	{
		get
		{
			return claimNumberField;
		}
		set
		{
			claimNumberField = value;
		}
	}

	public long TransID
	{
		get
		{
			return transIDField;
		}
		set
		{
			transIDField = value;
		}
	}

	[XmlIgnore]
	public bool TransIDSpecified
	{
		get
		{
			return transIDFieldSpecified;
		}
		set
		{
			transIDFieldSpecified = value;
		}
	}

	public string ClientIdentifier
	{
		get
		{
			return clientIdentifierField;
		}
		set
		{
			clientIdentifierField = value;
		}
	}

	public string AppID
	{
		get
		{
			return appIDField;
		}
		set
		{
			appIDField = value;
		}
	}

	public string AddToCF
	{
		get
		{
			return addToCFField;
		}
		set
		{
			addToCFField = value;
		}
	}
}
