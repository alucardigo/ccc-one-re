using System;
using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/quote")]
public class SupplierResponseQuote
{
	private long supplierIdField;

	private string supplierQuoteNumberField;

	private long respQuoteIdField;

	private bool respQuoteIdFieldSpecified;

	private string commentsField;

	private QuoteStatus quoteResponseStatusField;

	private bool quoteResponseStatusFieldSpecified;

	private DateTime quoteExpiryDateField;

	private bool quoteExpiryDateFieldSpecified;

	private decimal respFreightAmountField;

	private bool respFreightAmountFieldSpecified;

	private decimal respTaxAmountField;

	private bool respTaxAmountFieldSpecified;

	private decimal totalRespQuotePriceField;

	private bool totalRespQuotePriceFieldSpecified;

	private int totalRespQuoteQtyField;

	private bool totalRespQuoteQtyFieldSpecified;

	private SupplierResponseQuoteItem[] listQuoteItemResponseField;

	private ShippingLocation[] shipFromLocationField;

	private string aroVendorCodeField;

	private string aroDealerCodeField;

	private string referenceField1Field;

	private string referenceField2Field;

	private string referenceField3Field;

	private string referenceField4Field;

	private string referenceField5Field;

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

	public string supplierQuoteNumber
	{
		get
		{
			return supplierQuoteNumberField;
		}
		set
		{
			supplierQuoteNumberField = value;
		}
	}

	public long respQuoteId
	{
		get
		{
			return respQuoteIdField;
		}
		set
		{
			respQuoteIdField = value;
		}
	}

	[XmlIgnore]
	public bool respQuoteIdSpecified
	{
		get
		{
			return respQuoteIdFieldSpecified;
		}
		set
		{
			respQuoteIdFieldSpecified = value;
		}
	}

	public string comments
	{
		get
		{
			return commentsField;
		}
		set
		{
			commentsField = value;
		}
	}

	public QuoteStatus quoteResponseStatus
	{
		get
		{
			return quoteResponseStatusField;
		}
		set
		{
			quoteResponseStatusField = value;
		}
	}

	[XmlIgnore]
	public bool quoteResponseStatusSpecified
	{
		get
		{
			return quoteResponseStatusFieldSpecified;
		}
		set
		{
			quoteResponseStatusFieldSpecified = value;
		}
	}

	public DateTime quoteExpiryDate
	{
		get
		{
			return quoteExpiryDateField;
		}
		set
		{
			quoteExpiryDateField = value;
		}
	}

	[XmlIgnore]
	public bool quoteExpiryDateSpecified
	{
		get
		{
			return quoteExpiryDateFieldSpecified;
		}
		set
		{
			quoteExpiryDateFieldSpecified = value;
		}
	}

	public decimal respFreightAmount
	{
		get
		{
			return respFreightAmountField;
		}
		set
		{
			respFreightAmountField = value;
		}
	}

	[XmlIgnore]
	public bool respFreightAmountSpecified
	{
		get
		{
			return respFreightAmountFieldSpecified;
		}
		set
		{
			respFreightAmountFieldSpecified = value;
		}
	}

	public decimal respTaxAmount
	{
		get
		{
			return respTaxAmountField;
		}
		set
		{
			respTaxAmountField = value;
		}
	}

	[XmlIgnore]
	public bool respTaxAmountSpecified
	{
		get
		{
			return respTaxAmountFieldSpecified;
		}
		set
		{
			respTaxAmountFieldSpecified = value;
		}
	}

	public decimal totalRespQuotePrice
	{
		get
		{
			return totalRespQuotePriceField;
		}
		set
		{
			totalRespQuotePriceField = value;
		}
	}

	[XmlIgnore]
	public bool totalRespQuotePriceSpecified
	{
		get
		{
			return totalRespQuotePriceFieldSpecified;
		}
		set
		{
			totalRespQuotePriceFieldSpecified = value;
		}
	}

	public int totalRespQuoteQty
	{
		get
		{
			return totalRespQuoteQtyField;
		}
		set
		{
			totalRespQuoteQtyField = value;
		}
	}

	[XmlIgnore]
	public bool totalRespQuoteQtySpecified
	{
		get
		{
			return totalRespQuoteQtyFieldSpecified;
		}
		set
		{
			totalRespQuoteQtyFieldSpecified = value;
		}
	}

	[XmlElement("listQuoteItemResponse", IsNullable = true)]
	public SupplierResponseQuoteItem[] listQuoteItemResponse
	{
		get
		{
			return listQuoteItemResponseField;
		}
		set
		{
			listQuoteItemResponseField = value;
		}
	}

	[XmlElement("shipFromLocation")]
	public ShippingLocation[] shipFromLocation
	{
		get
		{
			return shipFromLocationField;
		}
		set
		{
			shipFromLocationField = value;
		}
	}

	public string aroVendorCode
	{
		get
		{
			return aroVendorCodeField;
		}
		set
		{
			aroVendorCodeField = value;
		}
	}

	public string aroDealerCode
	{
		get
		{
			return aroDealerCodeField;
		}
		set
		{
			aroDealerCodeField = value;
		}
	}

	public string referenceField1
	{
		get
		{
			return referenceField1Field;
		}
		set
		{
			referenceField1Field = value;
		}
	}

	public string referenceField2
	{
		get
		{
			return referenceField2Field;
		}
		set
		{
			referenceField2Field = value;
		}
	}

	public string referenceField3
	{
		get
		{
			return referenceField3Field;
		}
		set
		{
			referenceField3Field = value;
		}
	}

	public string referenceField4
	{
		get
		{
			return referenceField4Field;
		}
		set
		{
			referenceField4Field = value;
		}
	}

	public string referenceField5
	{
		get
		{
			return referenceField5Field;
		}
		set
		{
			referenceField5Field = value;
		}
	}
}
