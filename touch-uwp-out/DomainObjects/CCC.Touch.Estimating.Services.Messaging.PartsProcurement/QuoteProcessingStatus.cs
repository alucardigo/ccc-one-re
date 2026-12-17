using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/quote")]
[XmlRoot(Namespace = "http://services.mycccportal.com/procurement/quote", IsNullable = false)]
public class QuoteProcessingStatus
{
	private int numberOfSuppliersProcessedField;

	private int totalNumberOfSuppliersQuotingField;

	private ProcessingStatus overallStatusField;

	private SupplierIndividualStatusType[] supplierIndividualStatusField;

	public int numberOfSuppliersProcessed
	{
		get
		{
			return numberOfSuppliersProcessedField;
		}
		set
		{
			numberOfSuppliersProcessedField = value;
		}
	}

	public int totalNumberOfSuppliersQuoting
	{
		get
		{
			return totalNumberOfSuppliersQuotingField;
		}
		set
		{
			totalNumberOfSuppliersQuotingField = value;
		}
	}

	public ProcessingStatus overallStatus
	{
		get
		{
			return overallStatusField;
		}
		set
		{
			overallStatusField = value;
		}
	}

	[XmlElement("supplierIndividualStatus")]
	public SupplierIndividualStatusType[] supplierIndividualStatus
	{
		get
		{
			return supplierIndividualStatusField;
		}
		set
		{
			supplierIndividualStatusField = value;
		}
	}
}
