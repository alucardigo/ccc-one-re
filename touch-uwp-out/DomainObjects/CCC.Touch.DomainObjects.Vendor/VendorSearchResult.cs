using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Vendor;

public sealed class VendorSearchResult
{
	private string _name;

	public readonly ContactAddress Address = new ContactAddress();

	public List<ContactPhone> PhoneNumbers = new List<ContactPhone>();

	public List<Contact> Contacts = new List<Contact>();

	private string _webAddress;

	private string _emailAddress;

	private string _accountNumber;

	private decimal _discountPercent;

	private decimal _rebatePercent;

	private string _purchaseOrderFooter;

	private decimal _restockChargePercent;

	private decimal _restockFlatFee;

	private InvoicePaymentType _defaultInvoicePaymentType;

	private string _notificationFaxNumber;

	private string _notificationFaxExtension;

	private string _notificationEmail;

	private string _notificationEmail2;

	private string _notificationEmail3;

	public long? ID { get; set; }

	public int? RepairFacilityID { get; set; }

	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("Name", value, 1, 100, isNullValid: true);
			_name = value;
		}
	}

	public string WebAddress
	{
		get
		{
			return _webAddress;
		}
		set
		{
			Guard.AssertIsValidString("WebAddress", value, 0, 128, isNullValid: true);
			_webAddress = value;
		}
	}

	public string EmailAddress
	{
		get
		{
			return _emailAddress;
		}
		set
		{
			Guard.AssertIsValidString("EmailAddress", value, 0, 128, isNullValid: true);
			_emailAddress = value;
		}
	}

	public string AccountNumber
	{
		get
		{
			return _accountNumber;
		}
		set
		{
			Guard.AssertIsValidString("AccountNumber", value, 0, 50, isNullValid: true);
			_accountNumber = value;
		}
	}

	public int PaymentTermDays { get; set; }

	public int AverageDeliveryDays { get; set; }

	public decimal DiscountPercent
	{
		get
		{
			return _discountPercent;
		}
		set
		{
			_discountPercent = Math.Round(value * 1.000m, 3, MidpointRounding.AwayFromZero);
		}
	}

	public decimal RebatePercent
	{
		get
		{
			return _rebatePercent;
		}
		set
		{
			_rebatePercent = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public string PurchaseOrderFooter
	{
		get
		{
			return _purchaseOrderFooter;
		}
		set
		{
			Guard.AssertIsValidString("PurchaseOrderFooter", value, 0, 1000, isNullValid: true);
			_purchaseOrderFooter = value;
		}
	}

	public decimal RestockChargePercent
	{
		get
		{
			return _restockChargePercent;
		}
		set
		{
			_restockChargePercent = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal RestockFlatFee
	{
		get
		{
			return _restockFlatFee;
		}
		set
		{
			_restockFlatFee = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public InvoicePaymentType DefaultInvoicePaymentType
	{
		get
		{
			return _defaultInvoicePaymentType;
		}
		set
		{
			_defaultInvoicePaymentType = value;
		}
	}

	public bool IsPartOrSubletVendor { get; set; }

	public bool IsRentalVendor { get; set; }

	public bool IsTowVendor { get; set; }

	public bool IsOtherVendor { get; set; }

	public bool IsFaxNotified { get; set; }

	public string NotificationFaxNumber
	{
		get
		{
			return _notificationFaxNumber;
		}
		set
		{
			Guard.AssertIsValidString("NotificationFaxNumber", value, 0, 10, isNullValid: true);
			_notificationFaxNumber = value;
		}
	}

	public string NotificationFaxExtension
	{
		get
		{
			return _notificationFaxExtension;
		}
		set
		{
			Guard.AssertIsValidString("NotificationFaxExtension", value, 0, 8, isNullValid: true);
			_notificationFaxExtension = value;
		}
	}

	public bool IsEmailNotified { get; set; }

	public string NotificationEmail
	{
		get
		{
			return _notificationEmail;
		}
		set
		{
			Guard.AssertIsValidString("NotificationEmail", value, 0, 128, isNullValid: true);
			_notificationEmail = value;
		}
	}

	public string NotificationEmail2
	{
		get
		{
			return _notificationEmail2;
		}
		set
		{
			Guard.AssertIsValidString("NotificationEmail2", value, 0, 128, isNullValid: true);
			_notificationEmail2 = value;
		}
	}

	public string NotificationEmail3
	{
		get
		{
			return _notificationEmail3;
		}
		set
		{
			Guard.AssertIsValidString("NotificationEmail3", value, 0, 128, isNullValid: true);
			_notificationEmail3 = value;
		}
	}

	public int? OptionalOemSupplierExternalID { get; set; }

	public int? ReconditionedSupplierExternalID { get; set; }

	public int? AftermarketSupplierExternalID { get; set; }

	public bool IsHidden { get; set; }

	public string Notes { get; set; }

	public bool AllowElectronicOrdering { get; set; }

	public int? MasterVendorID { get; set; }

	public int? MasterVendorLocationID { get; set; }

	public VendorSearchResult()
	{
		DiscountPercent = 0m;
		DefaultInvoicePaymentType = InvoicePaymentType.OnAccount;
	}
}
