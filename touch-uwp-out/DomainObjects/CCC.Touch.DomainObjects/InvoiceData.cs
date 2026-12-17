using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Attachments;
using CCC.Touch.DomainObjects.Vendor;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects;

[DataContract(Name = "i")]
public sealed class InvoiceData
{
	private decimal _vendorDiscountPercent;

	private decimal _totalAmount;

	private decimal _freightAmount;

	private decimal _taxAmount;

	[DataMember(Name = "i")]
	public long? Id { get; set; }

	[DataMember(Name = "wi")]
	public long WorkfileId { get; set; }

	[DataMember(Name = "x")]
	public List<InvoiceDataItem> Items { get; set; }

	[DataMember(Name = "a")]
	public List<WorkfileAttachment> Attachments { get; set; }

	[DataMember(Name = "v")]
	public VendorData Vendor { get; set; }

	[DataMember(Name = "d")]
	public decimal VendorDiscountPercent
	{
		get
		{
			return _vendorDiscountPercent;
		}
		set
		{
			_vendorDiscountPercent = Math.Round(value * 1.00m, 3, MidpointRounding.AwayFromZero);
		}
	}

	[DataMember(Name = "s")]
	public InvoiceStatus Status { get; set; }

	[DataMember(Name = "pt")]
	public InvoicePaymentType PaymentType { get; set; }

	[DataMember(Name = "cn")]
	public string PaymentCheckNumber { get; set; }

	[DataMember(Name = "n")]
	public string Number { get; set; }

	[DataMember(Name = "ip")]
	public bool IsPostedToAccounting { get; set; }

	[DataMember(Name = "t")]
	public decimal TotalAmount
	{
		get
		{
			return _totalAmount;
		}
		set
		{
			_totalAmount = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	[DataMember(Name = "f")]
	public decimal FreightAmount
	{
		get
		{
			return _freightAmount;
		}
		set
		{
			_freightAmount = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	[DataMember(Name = "tax")]
	public decimal TaxAmount
	{
		get
		{
			return _taxAmount;
		}
		set
		{
			_taxAmount = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public int ItemReceiveQuantityTotal => Items.Aggregate(0, (int current, InvoiceDataItem invoiceItem) => current + invoiceItem.ReceiveQuantity);

	public decimal ItemCostTotal => Items.Sum((InvoiceDataItem x) => x.ExtendedCost);

	[DataMember(Name = "cd")]
	public DateTime? CreatedDateTime { get; set; }

	[DataMember(Name = "rd")]
	[CustomSerializer(typeof(DateCustomSerializer))]
	public DateTime ReceivedDate { get; set; }

	[DataMember(Name = "sr")]
	public InvoiceSource? Source { get; set; }

	[DataMember(Name = "ps")]
	public ProcurementInvoiceStatus? ProcurementStatus { get; set; }

	public InvoiceData()
	{
		Items = new List<InvoiceDataItem>();
		Attachments = new List<WorkfileAttachment>();
	}
}
