using System;
using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Attachments;
using CCC.Touch.DomainObjects.Vendor;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.CreditMemo;

[DataContract(Name = "cm")]
public sealed class CreditMemoData
{
	private string _vendorCreditNumber;

	private decimal _vendorRestockChargePercent;

	private decimal _vendorRestockFlatFee;

	private decimal _estimatedSubtotalAmount;

	private decimal _estimatedFreightAmount;

	private decimal _estimatedRestockChargeAmount;

	private decimal _estimatedTotalAmount;

	private decimal? _finalSubtotalAmount;

	private decimal? _finalFreightAmount;

	private decimal? _finalRestockChargeAmount;

	private decimal? _finalTotalAmount;

	private string _commentsToVendor;

	private string _comments;

	[DataMember(Name = "i")]
	public long? Id { get; set; }

	[DataMember(Name = "wi")]
	public long WorkfileId { get; set; }

	[DataMember(Name = "x")]
	public List<CreditMemoDataItem> Items { get; set; }

	[DataMember(Name = "a")]
	public List<WorkfileAttachment> Attachments { get; set; }

	[DataMember(Name = "t")]
	public CreditMemoType Type { get; set; }

	[DataMember(Name = "s")]
	public CreditMemoStatus Status { get; set; }

	[DataMember(Name = "n")]
	public int Number { get; set; }

	[DataMember(Name = "ip")]
	public bool IsPostedToAccounting { get; set; }

	[DataMember(Name = "v")]
	public VendorData Vendor { get; set; }

	[DataMember(Name = "vn")]
	public string VendorCreditNumber
	{
		get
		{
			return _vendorCreditNumber;
		}
		set
		{
			Guard.AssertIsValidString("VendorCreditNumber", value, 0, 50, isNullValid: true);
			_vendorCreditNumber = value;
		}
	}

	[DataMember(Name = "rp")]
	public decimal VendorRestockChargePercent
	{
		get
		{
			return _vendorRestockChargePercent;
		}
		set
		{
			_vendorRestockChargePercent = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	[DataMember(Name = "rf")]
	public decimal VendorRestockFlatFee
	{
		get
		{
			return _vendorRestockFlatFee;
		}
		set
		{
			_vendorRestockFlatFee = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	[DataMember(Name = "st")]
	public decimal EstimatedSubtotalAmount
	{
		get
		{
			return _estimatedSubtotalAmount;
		}
		set
		{
			_estimatedSubtotalAmount = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	[DataMember(Name = "fa")]
	public decimal EstimatedFreightAmount
	{
		get
		{
			return _estimatedFreightAmount;
		}
		set
		{
			_estimatedFreightAmount = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	[DataMember(Name = "rc")]
	public decimal EstimatedRestockChargeAmount
	{
		get
		{
			return _estimatedRestockChargeAmount;
		}
		set
		{
			_estimatedRestockChargeAmount = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	[DataMember(Name = "ta")]
	public decimal EstimatedTotalAmount
	{
		get
		{
			return _estimatedTotalAmount;
		}
		set
		{
			_estimatedTotalAmount = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	[DataMember(Name = "sa")]
	public decimal? FinalSubtotalAmount
	{
		get
		{
			return _finalSubtotalAmount;
		}
		set
		{
			_finalSubtotalAmount = value;
			if (value.HasValue)
			{
				_finalSubtotalAmount = Math.Round(value.Value * 1.00m, 2, MidpointRounding.AwayFromZero);
			}
		}
	}

	[DataMember(Name = "ff")]
	public decimal? FinalFreightAmount
	{
		get
		{
			return _finalFreightAmount;
		}
		set
		{
			_finalFreightAmount = value;
			if (value.HasValue)
			{
				_finalFreightAmount = Math.Round(value.Value * 1.00m, 2, MidpointRounding.AwayFromZero);
			}
		}
	}

	[DataMember(Name = "ra")]
	public decimal? FinalRestockChargeAmount
	{
		get
		{
			return _finalRestockChargeAmount;
		}
		set
		{
			_finalRestockChargeAmount = value;
			if (value.HasValue)
			{
				_finalRestockChargeAmount = Math.Round(value.Value * 1.00m, 2, MidpointRounding.AwayFromZero);
			}
		}
	}

	[DataMember(Name = "fd")]
	public decimal? FinalTotalAmount
	{
		get
		{
			return _finalTotalAmount;
		}
		set
		{
			_finalTotalAmount = value;
			if (value.HasValue)
			{
				_finalTotalAmount = Math.Round(value.Value * 1.00m, 2, MidpointRounding.AwayFromZero);
			}
		}
	}

	[DataMember(Name = "cr")]
	public DateTime? CreatedDateTime { get; set; }

	[DataMember(Name = "rd")]
	[CustomSerializer(typeof(DateCustomSerializer))]
	public DateTime ReturnedDate { get; set; }

	[DataMember(Name = "cd")]
	[CustomSerializer(typeof(DateCustomSerializer))]
	public DateTime? CreditedDate { get; set; }

	[DataMember(Name = "ii")]
	public long? InvoiceItemID { get; set; }

	[DataMember(Name = "cv")]
	public string CommentsToVendor
	{
		get
		{
			return _commentsToVendor;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("CommentsToVendor", trimmedString, 0, 500, isNullValid: true);
			_commentsToVendor = trimmedString;
		}
	}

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
			Guard.AssertIsValidString("Comments", trimmedString, 0, 500, isNullValid: true);
			_comments = trimmedString;
		}
	}

	[DataMember(Name = "is")]
	public bool IsSplit { get; set; }

	public CreditMemoData()
	{
		Items = new List<CreditMemoDataItem>();
		Attachments = new List<WorkfileAttachment>();
	}
}
