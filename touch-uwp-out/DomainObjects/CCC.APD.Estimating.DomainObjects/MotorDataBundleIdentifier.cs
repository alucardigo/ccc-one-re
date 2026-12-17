using System;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

public sealed class MotorDataBundleIdentifier : IDataBundleIdentifier
{
	private string _motorChapterId;

	private string _hashCode;

	public string Key => MotorChapterId;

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
}
