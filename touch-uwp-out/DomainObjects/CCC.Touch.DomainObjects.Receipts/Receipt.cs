using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.Attachments;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Receipts;

public class Receipt
{
	private decimal _payAmount;

	private string _checkNumber;

	private string _memo;

	public readonly List<WorkfileAttachment> Attachments = new List<WorkfileAttachment>();

	public long? Id { get; set; }

	public long RepairOrderId { get; set; }

	public ReceiptStatus Status { get; set; }

	public ReceiptSource Source { get; set; }

	public ReceiptType Type { get; set; }

	public bool IsPostedToAccounting { get; set; }

	public int CustomerPaymentNumber { get; set; }

	public decimal PayAmount
	{
		get
		{
			return _payAmount;
		}
		set
		{
			_payAmount = Math.Round(value * 1.00m, 2);
		}
	}

	public string SourceName { get; set; }

	public string ReceivedBy { get; set; }

	[CustomSerializer(typeof(DateCustomSerializer))]
	public DateTime ReceiptDate { get; set; }

	public string CheckNumber
	{
		get
		{
			return _checkNumber;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("CheckNumber", trimmedString, 0, 20, isNullValid: true);
			_checkNumber = trimmedString;
		}
	}

	public string Memo
	{
		get
		{
			return _memo;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("Memo", trimmedString, 0, 1000, isNullValid: true);
			_memo = trimmedString;
		}
	}

	public bool IsAdjustment { get; set; }

	public long? DepositId { get; set; }

	public ReceiptDepositStatus ReceiptDepositStatus
	{
		get
		{
			if (!DepositId.HasValue)
			{
				if (!Type.IsDepositable)
				{
					return ReceiptDepositStatus.DoNotDeposit;
				}
				return ReceiptDepositStatus.NotDeposited;
			}
			return ReceiptDepositStatus.Deposited;
		}
	}

	public Receipt()
	{
		Type = null;
		Source = ReceiptSource.Customer;
		Status = ReceiptStatus.Complete;
	}
}
