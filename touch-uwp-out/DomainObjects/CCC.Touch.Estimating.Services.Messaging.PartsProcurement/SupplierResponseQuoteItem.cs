using System;
using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.6.1055.0")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/quote")]
public class SupplierResponseQuoteItem
{
	private long quoteItemIdField;

	private bool quoteItemIdFieldSpecified;

	private long respQuoteItemIdField;

	private bool respQuoteItemIdFieldSpecified;

	private int lineNumberField;

	private bool lineNumberFieldSpecified;

	private int sequenceNumberField;

	private bool sequenceNumberFieldSpecified;

	private string oemPartNumberField;

	private string partDescriptionField;

	private PartTypeCode partTypeField;

	private string apsPartTypeField;

	private string stockNumberField;

	private string stockDescriptionField;

	private string drpField;

	private AfterMarketPartAttributes afterMarketPartDetailsField;

	private RecycledPartAttributes recycledPartDetailsField;

	private DeliveryMethodType deliveryMethodField;

	private bool deliveryMethodFieldSpecified;

	private string thumbnailImageURLField;

	private ImageURLType[] imageUrlField;

	private int respQuoteQtyField;

	private bool respQuoteQtyFieldSpecified;

	private DateTime respExpDeliveryDtField;

	private bool respExpDeliveryDtFieldSpecified;

	private int serviceDaysField;

	private bool serviceDaysFieldSpecified;

	private string commentsField;

	private decimal listPriceField;

	private bool listPriceFieldSpecified;

	private decimal netPriceField;

	private bool netPriceFieldSpecified;

	private AdditionalChargesType additionalChargesField;

	private PartAvailability partAvailabilityField;

	private string shippableField;

	private string locationIdField;

	private MfgRebateProgram mfgRebateProgramDetailsField;

	private string referenceField1Field;

	private string referenceField2Field;

	private string referenceField3Field;

	private string referenceField4Field;

	private string referenceField5Field;

	public long quoteItemId
	{
		get
		{
			return quoteItemIdField;
		}
		set
		{
			quoteItemIdField = value;
		}
	}

	[XmlIgnore]
	public bool quoteItemIdSpecified
	{
		get
		{
			return quoteItemIdFieldSpecified;
		}
		set
		{
			quoteItemIdFieldSpecified = value;
		}
	}

	public long respQuoteItemId
	{
		get
		{
			return respQuoteItemIdField;
		}
		set
		{
			respQuoteItemIdField = value;
		}
	}

	[XmlIgnore]
	public bool respQuoteItemIdSpecified
	{
		get
		{
			return respQuoteItemIdFieldSpecified;
		}
		set
		{
			respQuoteItemIdFieldSpecified = value;
		}
	}

	public int lineNumber
	{
		get
		{
			return lineNumberField;
		}
		set
		{
			lineNumberField = value;
		}
	}

	[XmlIgnore]
	public bool lineNumberSpecified
	{
		get
		{
			return lineNumberFieldSpecified;
		}
		set
		{
			lineNumberFieldSpecified = value;
		}
	}

	public int sequenceNumber
	{
		get
		{
			return sequenceNumberField;
		}
		set
		{
			sequenceNumberField = value;
		}
	}

	[XmlIgnore]
	public bool sequenceNumberSpecified
	{
		get
		{
			return sequenceNumberFieldSpecified;
		}
		set
		{
			sequenceNumberFieldSpecified = value;
		}
	}

	public string oemPartNumber
	{
		get
		{
			return oemPartNumberField;
		}
		set
		{
			oemPartNumberField = value;
		}
	}

	public string partDescription
	{
		get
		{
			return partDescriptionField;
		}
		set
		{
			partDescriptionField = value;
		}
	}

	public PartTypeCode partType
	{
		get
		{
			return partTypeField;
		}
		set
		{
			partTypeField = value;
		}
	}

	public string apsPartType
	{
		get
		{
			return apsPartTypeField;
		}
		set
		{
			apsPartTypeField = value;
		}
	}

	public string stockNumber
	{
		get
		{
			return stockNumberField;
		}
		set
		{
			stockNumberField = value;
		}
	}

	public string stockDescription
	{
		get
		{
			return stockDescriptionField;
		}
		set
		{
			stockDescriptionField = value;
		}
	}

	public string drp
	{
		get
		{
			return drpField;
		}
		set
		{
			drpField = value;
		}
	}

	public AfterMarketPartAttributes afterMarketPartDetails
	{
		get
		{
			return afterMarketPartDetailsField;
		}
		set
		{
			afterMarketPartDetailsField = value;
		}
	}

	public RecycledPartAttributes recycledPartDetails
	{
		get
		{
			return recycledPartDetailsField;
		}
		set
		{
			recycledPartDetailsField = value;
		}
	}

	public DeliveryMethodType deliveryMethod
	{
		get
		{
			return deliveryMethodField;
		}
		set
		{
			deliveryMethodField = value;
		}
	}

	[XmlIgnore]
	public bool deliveryMethodSpecified
	{
		get
		{
			return deliveryMethodFieldSpecified;
		}
		set
		{
			deliveryMethodFieldSpecified = value;
		}
	}

	public string thumbnailImageURL
	{
		get
		{
			return thumbnailImageURLField;
		}
		set
		{
			thumbnailImageURLField = value;
		}
	}

	[XmlElement("imageUrl")]
	public ImageURLType[] imageUrl
	{
		get
		{
			return imageUrlField;
		}
		set
		{
			imageUrlField = value;
		}
	}

	public int respQuoteQty
	{
		get
		{
			return respQuoteQtyField;
		}
		set
		{
			respQuoteQtyField = value;
		}
	}

	[XmlIgnore]
	public bool respQuoteQtySpecified
	{
		get
		{
			return respQuoteQtyFieldSpecified;
		}
		set
		{
			respQuoteQtyFieldSpecified = value;
		}
	}

	public DateTime respExpDeliveryDt
	{
		get
		{
			return respExpDeliveryDtField;
		}
		set
		{
			respExpDeliveryDtField = value;
		}
	}

	[XmlIgnore]
	public bool respExpDeliveryDtSpecified
	{
		get
		{
			return respExpDeliveryDtFieldSpecified;
		}
		set
		{
			respExpDeliveryDtFieldSpecified = value;
		}
	}

	public int serviceDays
	{
		get
		{
			return serviceDaysField;
		}
		set
		{
			serviceDaysField = value;
		}
	}

	[XmlIgnore]
	public bool serviceDaysSpecified
	{
		get
		{
			return serviceDaysFieldSpecified;
		}
		set
		{
			serviceDaysFieldSpecified = value;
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

	public decimal listPrice
	{
		get
		{
			return listPriceField;
		}
		set
		{
			listPriceField = value;
		}
	}

	[XmlIgnore]
	public bool listPriceSpecified
	{
		get
		{
			return listPriceFieldSpecified;
		}
		set
		{
			listPriceFieldSpecified = value;
		}
	}

	public decimal netPrice
	{
		get
		{
			return netPriceField;
		}
		set
		{
			netPriceField = value;
		}
	}

	[XmlIgnore]
	public bool netPriceSpecified
	{
		get
		{
			return netPriceFieldSpecified;
		}
		set
		{
			netPriceFieldSpecified = value;
		}
	}

	public AdditionalChargesType additionalCharges
	{
		get
		{
			return additionalChargesField;
		}
		set
		{
			additionalChargesField = value;
		}
	}

	public PartAvailability partAvailability
	{
		get
		{
			return partAvailabilityField;
		}
		set
		{
			partAvailabilityField = value;
		}
	}

	public string shippable
	{
		get
		{
			return shippableField;
		}
		set
		{
			shippableField = value;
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

	public MfgRebateProgram mfgRebateProgramDetails
	{
		get
		{
			return mfgRebateProgramDetailsField;
		}
		set
		{
			mfgRebateProgramDetailsField = value;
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

	public SupplierResponseQuoteItem()
	{
		shippableField = "Y";
	}
}
