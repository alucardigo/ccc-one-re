using System;
using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/quote")]
public class QuoteLineDetails
{
	private PartTypeCode partTypeField;

	private string partNumberField;

	private int lineNumberField;

	private long quoteItemIdField;

	private bool quoteItemIdFieldSpecified;

	private bool isCriticalField;

	private bool isCriticalFieldSpecified;

	private string descriptionField;

	private string groupDescField;

	private string subGroupDescField;

	private LocationTypeCode locationField;

	private bool locationFieldSpecified;

	private SideTypeCode sideField;

	private bool sideFieldSpecified;

	private string stockNumberField;

	private int quoteQtyField;

	private bool quoteQtyFieldSpecified;

	private double oemPriceField;

	private bool oemPriceFieldSpecified;

	private decimal listPriceField;

	private bool listPriceFieldSpecified;

	private decimal netPriceField;

	private bool netPriceFieldSpecified;

	private AdditionalChargesType additionalChargesField;

	private string commentsField;

	private DateTime deliveryDateField;

	private bool deliveryDateFieldSpecified;

	private AfterMarketPartAttributes afterMarketPartDetailsField;

	private RecycledPartAttributes recycledPartDetailsField;

	private string motorGroupField;

	private string motorSubGroupField;

	private long motorComponentField;

	private bool motorComponentFieldSpecified;

	private string motorAttachmentField;

	private string motorPositionField;

	private string motorLocationField;

	private int cccPartNumberField;

	private bool cccPartNumberFieldSpecified;

	private string catalogueNumberField;

	private string additionalLineInfo1Field;

	private string additionalLineInfo2Field;

	private string additionalLineInfo3Field;

	private string additionalLineInfo4Field;

	private string additionalLineInfo5Field;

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

	public string partNumber
	{
		get
		{
			return partNumberField;
		}
		set
		{
			partNumberField = value;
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

	public bool isCritical
	{
		get
		{
			return isCriticalField;
		}
		set
		{
			isCriticalField = value;
		}
	}

	[XmlIgnore]
	public bool isCriticalSpecified
	{
		get
		{
			return isCriticalFieldSpecified;
		}
		set
		{
			isCriticalFieldSpecified = value;
		}
	}

	public string description
	{
		get
		{
			return descriptionField;
		}
		set
		{
			descriptionField = value;
		}
	}

	public string groupDesc
	{
		get
		{
			return groupDescField;
		}
		set
		{
			groupDescField = value;
		}
	}

	public string subGroupDesc
	{
		get
		{
			return subGroupDescField;
		}
		set
		{
			subGroupDescField = value;
		}
	}

	public LocationTypeCode location
	{
		get
		{
			return locationField;
		}
		set
		{
			locationField = value;
		}
	}

	[XmlIgnore]
	public bool locationSpecified
	{
		get
		{
			return locationFieldSpecified;
		}
		set
		{
			locationFieldSpecified = value;
		}
	}

	public SideTypeCode side
	{
		get
		{
			return sideField;
		}
		set
		{
			sideField = value;
		}
	}

	[XmlIgnore]
	public bool sideSpecified
	{
		get
		{
			return sideFieldSpecified;
		}
		set
		{
			sideFieldSpecified = value;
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

	public int quoteQty
	{
		get
		{
			return quoteQtyField;
		}
		set
		{
			quoteQtyField = value;
		}
	}

	[XmlIgnore]
	public bool quoteQtySpecified
	{
		get
		{
			return quoteQtyFieldSpecified;
		}
		set
		{
			quoteQtyFieldSpecified = value;
		}
	}

	public double oemPrice
	{
		get
		{
			return oemPriceField;
		}
		set
		{
			oemPriceField = value;
		}
	}

	[XmlIgnore]
	public bool oemPriceSpecified
	{
		get
		{
			return oemPriceFieldSpecified;
		}
		set
		{
			oemPriceFieldSpecified = value;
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

	[XmlElement(DataType = "date")]
	public DateTime deliveryDate
	{
		get
		{
			return deliveryDateField;
		}
		set
		{
			deliveryDateField = value;
		}
	}

	[XmlIgnore]
	public bool deliveryDateSpecified
	{
		get
		{
			return deliveryDateFieldSpecified;
		}
		set
		{
			deliveryDateFieldSpecified = value;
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

	public string motorGroup
	{
		get
		{
			return motorGroupField;
		}
		set
		{
			motorGroupField = value;
		}
	}

	public string motorSubGroup
	{
		get
		{
			return motorSubGroupField;
		}
		set
		{
			motorSubGroupField = value;
		}
	}

	public long motorComponent
	{
		get
		{
			return motorComponentField;
		}
		set
		{
			motorComponentField = value;
		}
	}

	[XmlIgnore]
	public bool motorComponentSpecified
	{
		get
		{
			return motorComponentFieldSpecified;
		}
		set
		{
			motorComponentFieldSpecified = value;
		}
	}

	public string motorAttachment
	{
		get
		{
			return motorAttachmentField;
		}
		set
		{
			motorAttachmentField = value;
		}
	}

	public string motorPosition
	{
		get
		{
			return motorPositionField;
		}
		set
		{
			motorPositionField = value;
		}
	}

	public string motorLocation
	{
		get
		{
			return motorLocationField;
		}
		set
		{
			motorLocationField = value;
		}
	}

	public int cccPartNumber
	{
		get
		{
			return cccPartNumberField;
		}
		set
		{
			cccPartNumberField = value;
		}
	}

	[XmlIgnore]
	public bool cccPartNumberSpecified
	{
		get
		{
			return cccPartNumberFieldSpecified;
		}
		set
		{
			cccPartNumberFieldSpecified = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public string catalogueNumber
	{
		get
		{
			return catalogueNumberField;
		}
		set
		{
			catalogueNumberField = value;
		}
	}

	public string additionalLineInfo1
	{
		get
		{
			return additionalLineInfo1Field;
		}
		set
		{
			additionalLineInfo1Field = value;
		}
	}

	public string additionalLineInfo2
	{
		get
		{
			return additionalLineInfo2Field;
		}
		set
		{
			additionalLineInfo2Field = value;
		}
	}

	public string additionalLineInfo3
	{
		get
		{
			return additionalLineInfo3Field;
		}
		set
		{
			additionalLineInfo3Field = value;
		}
	}

	public string additionalLineInfo4
	{
		get
		{
			return additionalLineInfo4Field;
		}
		set
		{
			additionalLineInfo4Field = value;
		}
	}

	public string additionalLineInfo5
	{
		get
		{
			return additionalLineInfo5Field;
		}
		set
		{
			additionalLineInfo5Field = value;
		}
	}
}
