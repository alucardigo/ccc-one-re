using System;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Account;
using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.PurchaseOrder;

[DataContract(Name = "poi")]
public sealed class PurchaseOrderDataItem
{
	private AccountData _account;

	private PartType? _partType;

	private string _partNumber;

	private string _partDescription;

	private decimal _unitListPrice;

	private decimal _unitCost;

	private decimal _extendedCost;

	[DataMember(Name = "i")]
	public long? Id { get; set; }

	[DataMember(Name = "w")]
	public long? WorkfileItemId { get; set; }

	[DataMember(Name = "ic")]
	public bool IsCritical { get; set; }

	[DataMember(Name = "fi")]
	public long? FailedPurchaseOrderItemId { get; set; }

	[DataMember(Name = "u")]
	public int? UniqueSequenceNumber { get; set; }

	public bool IsOrphan => !WorkfileItemId.HasValue;

	[DataMember(Name = "a")]
	public AccountData Account
	{
		get
		{
			return _account;
		}
		set
		{
			Guard.RequireIsNotNull(value, "Account");
			_account = value;
		}
	}

	[DataMember(Name = "cpt")]
	public PartType? PartType
	{
		get
		{
			return _partType;
		}
		set
		{
			_partType = value;
		}
	}

	[DataMember(Name = "n")]
	public string PartNumber
	{
		get
		{
			return _partNumber;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("PartNumber", trimmedString, 0, 35, isNullValid: true);
			_partNumber = trimmedString;
		}
	}

	[DataMember(Name = "d")]
	public string PartDescription
	{
		get
		{
			return _partDescription;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("PartDescription", trimmedString, 0, 255, isNullValid: true);
			_partDescription = trimmedString;
		}
	}

	[DataMember(Name = "q")]
	public short OrderQuantity { get; set; }

	[DataMember(Name = "p")]
	public decimal UnitListPrice
	{
		get
		{
			return _unitListPrice;
		}
		set
		{
			_unitListPrice = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	[DataMember(Name = "c")]
	public decimal UnitCost
	{
		get
		{
			return _unitCost;
		}
		set
		{
			_unitCost = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	[DataMember(Name = "ec")]
	public decimal ExtendedCost
	{
		get
		{
			return _extendedCost;
		}
		set
		{
			_extendedCost = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	[IgnoreDataMember]
	public Guid ClientItemCorrellationGuid { get; set; }

	[DataMember(Name = "vq")]
	public long? VendorQuoteItemId { get; set; }

	[DataMember(Name = "sn")]
	public string StockNumber { get; set; }

	[DataMember(Name = "qi")]
	public long? SipQuoteId { get; set; }

	[DataMember(Name = "pt")]
	public string ApsPartType { get; set; }

	[DataMember(Name = "pi")]
	public int? SipPartTypeId { get; set; }

	[DataMember(Name = "cc")]
	public string CarrierCode { get; set; }

	[DataMember(Name = "qn")]
	public string SupplierQuoteNumber { get; set; }

	[DataMember(Name = "sqi")]
	public long? SipQuoteItemID { get; set; }

	[DataMember(Name = "ssn")]
	public long? SipSupplierNumber { get; set; }

	public PurchaseOrderDataItem()
	{
		ClientItemCorrellationGuid = Guid.Empty;
	}
}
