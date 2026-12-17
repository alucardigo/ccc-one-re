using System;
using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Vendor;

[DataContract(Name = "v")]
public class VendorData
{
	private string _name;

	private string _webAddress;

	private string _emailAddress;

	private string _accountNumber;

	private decimal _discountPercent;

	private decimal _rebatePercent;

	private string _purchaseOrderFooter;

	private decimal _restockChargePercent;

	private decimal _restockFlatFee;

	private string _notificationFaxNumber;

	private string _notificationFaxExtension;

	private string _notificationEmail;

	private string _notificationEmail2;

	private string _notificationEmail3;

	[DataMember(Name = "a")]
	public readonly ContactAddress Address = new ContactAddress();

	[DataMember(Name = "i")]
	public long? ID { get; set; }

	[DataMember(Name = "pn")]
	public List<ContactPhone> PhoneNumbers { get; set; }

	[DataMember(Name = "c")]
	public List<Contact> Contacts { get; set; }

	[DataMember(Name = "n")]
	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("Name", trimmedString, 1, 100, isNullValid: true);
			_name = trimmedString;
		}
	}

	[DataMember(Name = "wa")]
	public string WebAddress
	{
		get
		{
			return _webAddress;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("WebAddress", trimmedString, 0, 128, isNullValid: true);
			_webAddress = trimmedString;
		}
	}

	[DataMember(Name = "e")]
	public string EmailAddress
	{
		get
		{
			return _emailAddress;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("EmailAddress", trimmedString, 0, 128, isNullValid: true);
			_emailAddress = trimmedString;
		}
	}

	[DataMember(Name = "an")]
	public string AccountNumber
	{
		get
		{
			return _accountNumber;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("AccountNumber", trimmedString, 0, 50, isNullValid: true);
			_accountNumber = trimmedString;
		}
	}

	[DataMember(Name = "pd")]
	public int PaymentTermDays { get; set; }

	[DataMember(Name = "dd")]
	public int AverageDeliveryDays { get; set; }

	[DataMember(Name = "d")]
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

	[DataMember(Name = "r")]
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

	[DataMember(Name = "f")]
	public string PurchaseOrderFooter
	{
		get
		{
			return _purchaseOrderFooter;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("PurchaseOrderFooter", trimmedString, 0, 1000, isNullValid: true);
			_purchaseOrderFooter = trimmedString;
		}
	}

	[DataMember(Name = "rc")]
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

	[DataMember(Name = "rf")]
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

	[DataMember(Name = "pt")]
	public InvoicePaymentType DefaultInvoicePaymentType { get; set; }

	[DataMember(Name = "s")]
	public bool IsPartOrSubletVendor { get; set; }

	[DataMember(Name = "rv")]
	public bool IsRentalVendor { get; set; }

	[DataMember(Name = "tv")]
	public bool IsTowVendor { get; set; }

	[DataMember(Name = "io")]
	public bool IsOtherVendor { get; set; }

	[DataMember(Name = "if")]
	public bool IsFaxNotified { get; set; }

	[DataMember(Name = "nf")]
	public string NotificationFaxNumber
	{
		get
		{
			return _notificationFaxNumber;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("NotificationFaxNumber", trimmedString, 0, 10, isNullValid: true);
			_notificationFaxNumber = trimmedString;
		}
	}

	[DataMember(Name = "nfe")]
	public string NotificationFaxExtension
	{
		get
		{
			return _notificationFaxExtension;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("NotificationFaxExtension", trimmedString, 0, 8, isNullValid: true);
			_notificationFaxExtension = trimmedString;
		}
	}

	[DataMember(Name = "in")]
	public bool IsEmailNotified { get; set; }

	[DataMember(Name = "e1")]
	public string NotificationEmail
	{
		get
		{
			return _notificationEmail;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("NotificationEmail", trimmedString, 0, 128, isNullValid: true);
			_notificationEmail = trimmedString;
		}
	}

	[DataMember(Name = "e2")]
	public string NotificationEmail2
	{
		get
		{
			return _notificationEmail2;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("NotificationEmail2", trimmedString, 0, 128, isNullValid: true);
			_notificationEmail2 = trimmedString;
		}
	}

	[DataMember(Name = "e3")]
	public string NotificationEmail3
	{
		get
		{
			return _notificationEmail3;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("NotificationEmail3", trimmedString, 0, 128, isNullValid: true);
			_notificationEmail3 = trimmedString;
		}
	}

	[DataMember(Name = "nt")]
	public string Notes { get; set; }

	[DataMember(Name = "ie")]
	public bool? AllowElectronicOrdering { get; set; }

	[DataMember(Name = "mln")]
	public string MasterVendorLocationName { get; set; }

	[DataMember(Name = "mvi")]
	public int? MasterVendorID { get; set; }

	[DataMember(Name = "mli")]
	public int? MasterVendorLocationID { get; set; }

	[IgnoreDataMember]
	public int RepairerID { get; set; }

	public VendorData()
	{
		PhoneNumbers = new List<ContactPhone>();
		Contacts = new List<Contact>();
	}
}
