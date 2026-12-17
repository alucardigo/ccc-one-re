using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/quote")]
public class QuoteSupplierType
{
	private string supplierIdField;

	private string locationIdField;

	private string supplierNameField;

	public string supplierId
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

	public string locationId
	{
		get
		{
			return locationIdField;
		}
		set
		{
			locationIdField = value;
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
}
