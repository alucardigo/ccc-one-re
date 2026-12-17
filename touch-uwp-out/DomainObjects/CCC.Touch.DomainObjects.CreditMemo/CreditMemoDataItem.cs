using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.CreditMemo;

[DataContract(Name = "cmi")]
public sealed class CreditMemoDataItem
{
	private long? _id;

	private long _invoiceItemID;

	private short _returnQuantity;

	private string _returnReasonDescription;

	[DataMember(Name = "i")]
	public long? Id
	{
		get
		{
			return _id;
		}
		set
		{
			_id = value;
		}
	}

	[DataMember(Name = "ii")]
	public long InvoiceItemId
	{
		get
		{
			return _invoiceItemID;
		}
		set
		{
			_invoiceItemID = value;
		}
	}

	[DataMember(Name = "r")]
	public short ReturnQuantity
	{
		get
		{
			return _returnQuantity;
		}
		set
		{
			_returnQuantity = value;
		}
	}

	[DataMember(Name = "d")]
	public string ReturnReasonDescription
	{
		get
		{
			return _returnReasonDescription;
		}
		set
		{
			Guard.AssertIsValidString("ReturnReasonDescription", value, 0, 50);
			_returnReasonDescription = value;
		}
	}
}
