using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(AnonymousType = true, Namespace = "http://services.mycccportal.com/procurement/quote")]
[XmlRoot(Namespace = "http://services.mycccportal.com/procurement/quote", IsNullable = false)]
public class QuoteIdentifier
{
	private long quoteIdField;

	private string repairOrderNumberField;

	private string claimNumberField;

	private string documentNameField;

	private QuoteStatus documentStatusField;

	private bool documentStatusFieldSpecified;

	private string quoteExternalIdField;

	public long quoteId
	{
		get
		{
			return quoteIdField;
		}
		set
		{
			quoteIdField = value;
		}
	}

	public string repairOrderNumber
	{
		get
		{
			return repairOrderNumberField;
		}
		set
		{
			repairOrderNumberField = value;
		}
	}

	public string claimNumber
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

	public string documentName
	{
		get
		{
			return documentNameField;
		}
		set
		{
			documentNameField = value;
		}
	}

	public QuoteStatus documentStatus
	{
		get
		{
			return documentStatusField;
		}
		set
		{
			documentStatusField = value;
		}
	}

	[XmlIgnore]
	public bool documentStatusSpecified
	{
		get
		{
			return documentStatusFieldSpecified;
		}
		set
		{
			documentStatusFieldSpecified = value;
		}
	}

	public string quoteExternalId
	{
		get
		{
			return quoteExternalIdField;
		}
		set
		{
			quoteExternalIdField = value;
		}
	}
}
