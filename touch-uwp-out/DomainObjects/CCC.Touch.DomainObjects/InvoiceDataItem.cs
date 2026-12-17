using System;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Account;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract(Name = "ii")]
public sealed class InvoiceDataItem
{
	private AccountData _account;

	private string _partNumber;

	private string _partDescription;

	private decimal _unitListPrice;

	private decimal _unitCost;

	private decimal _vendorDiscountPercent;

	[DataMember(Name = "i")]
	public long? Id { get; set; }

	[DataMember(Name = "wi")]
	public long? WorkfileItemId { get; set; }

	[DataMember(Name = "pi")]
	public long? PurchaseOrderItemId { get; set; }

	public bool IsOrphan
	{
		get
		{
			if (!WorkfileItemId.HasValue)
			{
				return !PurchaseOrderItemId.HasValue;
			}
			return false;
		}
	}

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

	[DataMember(Name = "p")]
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
			Guard.AssertIsValidString("PartDescription", trimmedString, 0, 100, isNullValid: true);
			_partDescription = trimmedString;
		}
	}

	[DataMember(Name = "r")]
	public short ReceiveQuantity { get; set; }

	[DataMember(Name = "l")]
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

	[DataMember(Name = "e")]
	public decimal ExtendedCost => _unitCost * (decimal)ReceiveQuantity;

	[DataMember(Name = "dp")]
	public decimal DiscountPercent
	{
		get
		{
			if (!(UnitListPrice == 0m))
			{
				return Math.Round(1.00m - UnitCost / UnitListPrice, 3, MidpointRounding.AwayFromZero);
			}
			return 0m;
		}
	}

	[DataMember(Name = "vp")]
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
}
