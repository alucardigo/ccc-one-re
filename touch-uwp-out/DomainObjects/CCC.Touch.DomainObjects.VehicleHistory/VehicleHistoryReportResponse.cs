using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.VehicleHistory;

[GeneratedCode("xsd", "2.0.50727.42")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/vinreportwebservice/xsd")]
[XmlRoot("ReportResponse", Namespace = "http://www.cccis.com/vinreportwebservice/xsd", IsNullable = false)]
public class VehicleHistoryReportResponse
{
	private string vINField;

	private string errorMessageField;

	private string vinDecodeMessageField;

	private long transIDField;

	private bool transIDFieldSpecified;

	private string reportPayloadField;

	private string clientIdentifierField;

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

	public string ErrorMessage
	{
		get
		{
			return errorMessageField;
		}
		set
		{
			errorMessageField = value;
		}
	}

	public string VinDecodeMessage
	{
		get
		{
			return vinDecodeMessageField;
		}
		set
		{
			vinDecodeMessageField = value;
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

	public string ReportPayload
	{
		get
		{
			return reportPayloadField;
		}
		set
		{
			reportPayloadField = value;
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
}
