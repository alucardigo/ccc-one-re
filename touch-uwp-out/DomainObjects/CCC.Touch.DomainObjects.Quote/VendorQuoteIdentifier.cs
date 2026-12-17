using System;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Quote;

public sealed class VendorQuoteIdentifier
{
	private string _key;

	public long SipQuoteId { get; set; }

	public long SipQuoteItemId { get; set; }

	public string ExternalSupplierQuoteNumber { get; set; }

	public string Key
	{
		get
		{
			if (_key == null)
			{
				Guard.AssertRange("SipQuoteID", SipQuoteId, 1L, long.MaxValue);
				Guard.AssertRange("SipQuoteItemID", SipQuoteItemId, 1L, long.MaxValue);
				_key = ((ExternalSupplierQuoteNumber != null) ? string.Format("{0}-{1}-{2}", new object[3] { SipQuoteId, SipQuoteItemId, ExternalSupplierQuoteNumber }) : string.Format("{0}-{1}", new object[2] { SipQuoteId, SipQuoteItemId }));
			}
			return _key;
		}
	}

	public static VendorQuoteIdentifier Parse(string key)
	{
		Guard.RequireIsNotNullOrEmpty("key", key);
		string[] array = key.Split(new string[1] { "-" }, StringSplitOptions.None);
		if (!long.TryParse(array[0], out var result))
		{
			throw new ArgumentException($"Invalid key detected: {key}");
		}
		if (!long.TryParse(array[1], out var result2))
		{
			throw new ArgumentException($"Invalid key detected: {key}");
		}
		return new VendorQuoteIdentifier
		{
			SipQuoteId = result,
			SipQuoteItemId = result2,
			ExternalSupplierQuoteNumber = ((array.Length == 3) ? array[2] : null)
		};
	}

	public static string GetSupplierQuoteNumber(string quoteNumber)
	{
		if (string.IsNullOrEmpty(quoteNumber))
		{
			return null;
		}
		string[] array = quoteNumber.Split(new char[1] { '-' }, StringSplitOptions.RemoveEmptyEntries);
		if (array.Length != 3)
		{
			return quoteNumber;
		}
		return array[2];
	}
}
