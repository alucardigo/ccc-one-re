using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class SupplierIndividualStatusType
{
	private long supplierIdField;

	private string supplierNameField;

	private ProcessingStatus statusField;

	public long supplierId
	{
		get
		{
			return supplierIdField;
		}
		set
		{
			supplierIdField = value;
		}
	}

	public string supplierName
	{
		get
		{
			return supplierNameField;
		}
		set
		{
			supplierNameField = value;
		}
	}

	public ProcessingStatus status
	{
		get
		{
			return statusField;
		}
		set
		{
			statusField = value;
		}
	}
}
