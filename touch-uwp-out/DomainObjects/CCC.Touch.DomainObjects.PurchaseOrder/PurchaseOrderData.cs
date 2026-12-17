using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.PartsProcurement;
using CCC.Touch.DomainObjects.User;
using CCC.Touch.DomainObjects.Vendor;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.PurchaseOrder;

[DataContract(Name = "po")]
public sealed class PurchaseOrderData
{
	private decimal _vendorDiscountPercent;

	private string _comments;

	private string _paintCode;

	private string _trimCode;

	[DataMember(Name = "i")]
	public long? Id { get; set; }

	[DataMember(Name = "w")]
	public long WorkfileId { get; set; }

	[DataMember(Name = "it")]
	public List<PurchaseOrderDataItem> Items { get; set; }

	[DataMember(Name = "s")]
	public PurchaseOrderStatus Status { get; set; }

	[DataMember(Name = "n")]
	public int Number { get; set; }

	[DataMember(Name = "v")]
	public VendorData Vendor { get; set; }

	[DataMember(Name = "d")]
	public decimal VendorDiscountPercent
	{
		get
		{
			if (Source != PurchaseOrderSource.OpsTrax)
			{
				return _vendorDiscountPercent;
			}
			return 0m;
		}
		set
		{
			_vendorDiscountPercent = Math.Round(value * 1.00m, 3, MidpointRounding.AwayFromZero);
		}
	}

	public decimal TotalAmount => Items.Sum((PurchaseOrderDataItem x) => x.UnitCost * (decimal)x.OrderQuantity);

	[DataMember(Name = "c")]
	public string Comments
	{
		get
		{
			return _comments;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("Comments", trimmedString, 0, 5000, isNullValid: true);
			_comments = trimmedString;
		}
	}

	public UserData CreatedByUser { get; set; }

	[DataMember(Name = "cr")]
	public DateTime? CreatedDateTime { get; set; }

	[DataMember(Name = "rd")]
	[CustomSerializer(typeof(DateCustomSerializer))]
	public DateTime? RequiredDeliveryDate { get; set; }

	[DataMember(Name = "ed")]
	[CustomSerializer(typeof(DateCustomSerializer))]
	public DateTime? ExpectedDeliveryDate { get; set; }

	[DataMember(Name = "p")]
	public string PaintCode
	{
		get
		{
			return _paintCode;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("PaintCode", trimmedString, 0, 15, isNullValid: true);
			_paintCode = trimmedString;
		}
	}

	[DataMember(Name = "t")]
	public string TrimCode
	{
		get
		{
			return _trimCode;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("TrimCode", trimmedString, 0, 20, isNullValid: true);
			_trimCode = trimmedString;
		}
	}

	[DataMember(Name = "sr")]
	public PurchaseOrderSource? Source { get; set; }

	[DataMember(Name = "ei")]
	public string ExternalOrderID { get; set; }

	[DataMember(Name = "ps")]
	public ProcurementStatus? ProcurementStatus { get; set; }

	[DataMember(Name = "e")]
	public string CreatorEmailAddress { get; set; }

	[DataMember(Name = "fit")]
	public List<PurchaseOrderDataItem> FailedItems { get; set; }

	[DataMember(Name = "nit")]
	public List<PurchaseOrderDataItem> NonOrderedItems { get; set; }

	public PurchaseOrderData()
	{
		Status = PurchaseOrderStatus.Complete;
		VendorDiscountPercent = 0m;
		Items = new List<PurchaseOrderDataItem>();
		FailedItems = new List<PurchaseOrderDataItem>();
		NonOrderedItems = new List<PurchaseOrderDataItem>();
	}
}
