using System;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Aftermarket;

public sealed class AftermarketDataBundleIdentifier : IDataBundleIdentifier
{
	private string _motorChapterId;

	private string _stateCode;

	private string _hashCode;

	public string Key => GenerateKey(MotorChapterId, StateCode);

	public string AnalyticsKey => GenerateKey(MotorChapterId, StateCode).Replace("-", "_");

	[DataMember(Name = "mid")]
	public string MotorChapterId
	{
		get
		{
			return _motorChapterId;
		}
		set
		{
			Guard.AssertIsValidString("MotorChapterId", value, 1, 7);
			_motorChapterId = value;
		}
	}

	[DataMember(Name = "sc")]
	public string StateCode
	{
		get
		{
			return _stateCode;
		}
		set
		{
			Guard.AssertIsValidString("StateCode", value, 2, 2);
			_stateCode = value;
		}
	}

	[DataMember(Name = "hc")]
	public string HashCode
	{
		get
		{
			return _hashCode;
		}
		set
		{
			Guard.AssertIsValidString("HashCode", value, 32, 32, isNullValid: true);
			_hashCode = value;
		}
	}

	[DataMember(Name = "sz")]
	public short? SizeKb { get; set; }

	[DataMember(Name = "u")]
	public DateTime? LastUpdateDateTime { get; set; }

	public static string GenerateKey(string motorChapterId, string stateCode)
	{
		return motorChapterId + "-" + stateCode;
	}
}
