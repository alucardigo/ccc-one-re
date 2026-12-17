using System;
using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/quote")]
[XmlRoot(Namespace = "http://services.mycccportal.com/procurement/quote", IsNullable = false)]
public class Quote
{
	private long quoteIdField;

	private bool quoteIdFieldSpecified;

	private string quoteExternalIdField;

	private long oecEstimateIdField;

	private bool oecEstimateIdFieldSpecified;

	private string workFileIdField;

	private string claimNumberField;

	private string repairOrderNumberField;

	private QuoteStatus documentStatusField;

	private bool documentStatusFieldSpecified;

	private string documentNameField;

	private EstimateDetails estimateDetailsField;

	private int recycleSupplierRangeField;

	private bool recycleSupplierRangeFieldSpecified;

	private ClientType locationTypeField;

	private string assignmentTypeField;

	private string appraiserIdField;

	private string claimOfficeIdField;

	private InsuranceCompany insuranceCompanyField;

	private RepairFacility repairFacilityLocationField;

	private ShippingLocation shipToLocationField;

	private Vehicle vehicleInfoField;

	private OwnerDetailsType ownerDetailsField;

	private DateTime requiredDeliveryDateField;

	private int itemsOrderedField;

	private bool itemsOrderedFieldSpecified;

	private string commentsField;

	private QuoteLineDetails[] partLineItemsField;

	private QuoteSupplierType[] supplierListField;

	private SupplierResponseQuote[] quoteResponseField;

	private DateTime createdDateField;

	private bool createdDateFieldSpecified;

	private string additionalInfo1Field;

	private string additionalInfo2Field;

	private string additionalInfo3Field;

	private string additionalInfo4Field;

	private string additionalInfo5Field;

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

	[XmlIgnore]
	public bool quoteIdSpecified
	{
		get
		{
			return quoteIdFieldSpecified;
		}
		set
		{
			quoteIdFieldSpecified = value;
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

	public long oecEstimateId
	{
		get
		{
			return oecEstimateIdField;
		}
		set
		{
			oecEstimateIdField = value;
		}
	}

	[XmlIgnore]
	public bool oecEstimateIdSpecified
	{
		get
		{
			return oecEstimateIdFieldSpecified;
		}
		set
		{
			oecEstimateIdFieldSpecified = value;
		}
	}

	public string workFileId
	{
		get
		{
			return workFileIdField;
		}
		set
		{
			workFileIdField = value;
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

	public EstimateDetails estimateDetails
	{
		get
		{
			return estimateDetailsField;
		}
		set
		{
			estimateDetailsField = value;
		}
	}

	public int recycleSupplierRange
	{
		get
		{
			return recycleSupplierRangeField;
		}
		set
		{
			recycleSupplierRangeField = value;
		}
	}

	[XmlIgnore]
	public bool recycleSupplierRangeSpecified
	{
		get
		{
			return recycleSupplierRangeFieldSpecified;
		}
		set
		{
			recycleSupplierRangeFieldSpecified = value;
		}
	}

	public ClientType locationType
	{
		get
		{
			return locationTypeField;
		}
		set
		{
			locationTypeField = value;
		}
	}

	public string assignmentType
	{
		get
		{
			return assignmentTypeField;
		}
		set
		{
			assignmentTypeField = value;
		}
	}

	public string appraiserId
	{
		get
		{
			return appraiserIdField;
		}
		set
		{
			appraiserIdField = value;
		}
	}

	public string claimOfficeId
	{
		get
		{
			return claimOfficeIdField;
		}
		set
		{
			claimOfficeIdField = value;
		}
	}

	public InsuranceCompany insuranceCompany
	{
		get
		{
			return insuranceCompanyField;
		}
		set
		{
			insuranceCompanyField = value;
		}
	}

	public RepairFacility repairFacilityLocation
	{
		get
		{
			return repairFacilityLocationField;
		}
		set
		{
			repairFacilityLocationField = value;
		}
	}

	public ShippingLocation shipToLocation
	{
		get
		{
			return shipToLocationField;
		}
		set
		{
			shipToLocationField = value;
		}
	}

	public Vehicle vehicleInfo
	{
		get
		{
			return vehicleInfoField;
		}
		set
		{
			vehicleInfoField = value;
		}
	}

	public OwnerDetailsType ownerDetails
	{
		get
		{
			return ownerDetailsField;
		}
		set
		{
			ownerDetailsField = value;
		}
	}

	public DateTime requiredDeliveryDate
	{
		get
		{
			return requiredDeliveryDateField;
		}
		set
		{
			requiredDeliveryDateField = value;
		}
	}

	public int itemsOrdered
	{
		get
		{
			return itemsOrderedField;
		}
		set
		{
			itemsOrderedField = value;
		}
	}

	[XmlIgnore]
	public bool itemsOrderedSpecified
	{
		get
		{
			return itemsOrderedFieldSpecified;
		}
		set
		{
			itemsOrderedFieldSpecified = value;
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

	[XmlArrayItem("lineItem", IsNullable = false)]
	public QuoteLineDetails[] partLineItems
	{
		get
		{
			return partLineItemsField;
		}
		set
		{
			partLineItemsField = value;
		}
	}

	[XmlArrayItem("supplier", IsNullable = false)]
	public QuoteSupplierType[] supplierList
	{
		get
		{
			return supplierListField;
		}
		set
		{
			supplierListField = value;
		}
	}

	[XmlElement("quoteResponse")]
	public SupplierResponseQuote[] quoteResponse
	{
		get
		{
			return quoteResponseField;
		}
		set
		{
			quoteResponseField = value;
		}
	}

	public DateTime createdDate
	{
		get
		{
			return createdDateField;
		}
		set
		{
			createdDateField = value;
		}
	}

	[XmlIgnore]
	public bool createdDateSpecified
	{
		get
		{
			return createdDateFieldSpecified;
		}
		set
		{
			createdDateFieldSpecified = value;
		}
	}

	public string additionalInfo1
	{
		get
		{
			return additionalInfo1Field;
		}
		set
		{
			additionalInfo1Field = value;
		}
	}

	public string additionalInfo2
	{
		get
		{
			return additionalInfo2Field;
		}
		set
		{
			additionalInfo2Field = value;
		}
	}

	public string additionalInfo3
	{
		get
		{
			return additionalInfo3Field;
		}
		set
		{
			additionalInfo3Field = value;
		}
	}

	public string additionalInfo4
	{
		get
		{
			return additionalInfo4Field;
		}
		set
		{
			additionalInfo4Field = value;
		}
	}

	public string additionalInfo5
	{
		get
		{
			return additionalInfo5Field;
		}
		set
		{
			additionalInfo5Field = value;
		}
	}
}
