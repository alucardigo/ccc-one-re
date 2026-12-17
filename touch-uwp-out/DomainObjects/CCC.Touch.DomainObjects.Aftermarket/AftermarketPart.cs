using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Aftermarket;

[DataContract]
public sealed class AftermarketPart
{
	private short _dealerId;

	private string _oemPartNumber;

	private string _amPartNumber;

	private decimal _partPrice;

	private byte _partStatusId;

	private bool _isCapaBook;

	[DataMember(Name = "d")]
	public short DealerID
	{
		get
		{
			return _dealerId;
		}
		set
		{
			Guard.AssertRange("DealerId", value, (short)1, short.MaxValue);
			_dealerId = value;
		}
	}

	[DataMember(Name = "o")]
	public string OemPartNumber
	{
		get
		{
			return _oemPartNumber;
		}
		set
		{
			Guard.AssertIsValidString("OemPartNumber", value, 1, 25);
			_oemPartNumber = value;
		}
	}

	[DataMember(Name = "a")]
	public string AmPartNumber
	{
		get
		{
			return _amPartNumber;
		}
		set
		{
			Guard.AssertIsValidString("AmPartNumber", value, 1, 25);
			_amPartNumber = value;
		}
	}

	[DataMember(Name = "p")]
	public decimal Price
	{
		get
		{
			return _partPrice;
		}
		set
		{
			Guard.AssertRange("PartPrice", value, 0m, 9223372036854775807m);
			_partPrice = value;
		}
	}

	[DataMember(Name = "s")]
	public byte PartStatusId
	{
		get
		{
			return _partStatusId;
		}
		set
		{
			Guard.AssertRange("PartStatusId", value, 0, byte.MaxValue);
			_partStatusId = value;
		}
	}

	[DataMember(Name = "c")]
	public bool IsCapaBook
	{
		get
		{
			return _isCapaBook;
		}
		set
		{
			_isCapaBook = value;
		}
	}
}
