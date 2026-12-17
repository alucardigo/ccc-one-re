using System.Runtime.Serialization;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class TireDealerZipRange
{
	public readonly ShortZipCodeRange ZipCodeRange;

	private int _dealerID;

	[DataMember(Name = "did")]
	public int DealerID
	{
		get
		{
			return _dealerID;
		}
		set
		{
			_dealerID = value;
		}
	}

	[DataMember(Name = "zcb")]
	public string ZipCodeBegin
	{
		get
		{
			return ZipCodeRange.LowZipCode;
		}
		set
		{
			ZipCodeRange.LowZipCode = value;
		}
	}

	[DataMember(Name = "zce")]
	public string ZipCodeEnd
	{
		get
		{
			return ZipCodeRange.HighZipCode;
		}
		set
		{
			ZipCodeRange.HighZipCode = value;
		}
	}

	public TireDealerZipRange()
	{
		ZipCodeRange = new ShortZipCodeRange();
	}
}
