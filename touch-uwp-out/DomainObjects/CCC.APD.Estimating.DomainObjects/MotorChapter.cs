using System;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public class MotorChapter
{
	private string _id;

	private byte _version;

	private string _dataBundleHashCode;

	[DataMember(Name = "id")]
	public string ID
	{
		get
		{
			return _id;
		}
		set
		{
			Guard.AssertIsValidString("ID", value, 1, 7);
			_id = value;
		}
	}

	[DataMember(Name = "pd")]
	public DateTime ProductionDate { get; set; }

	[DataMember(Name = "v")]
	public byte Version
	{
		get
		{
			return _version;
		}
		set
		{
			Guard.AssertRange("Version", value, (byte)1, byte.MaxValue);
			_version = value;
		}
	}

	[DataMember(Name = "ud")]
	public DateTime? DataBundleUpdateDateTime { get; set; }

	[DataMember(Name = "hc")]
	public string DataBundleHashCode
	{
		get
		{
			return _dataBundleHashCode;
		}
		set
		{
			Guard.AssertIsValidString("DataBundleHashCode", value, 32, 32, isNullValid: true);
			_dataBundleHashCode = value;
		}
	}

	[DataMember(Name = "sz")]
	public short? DataBundleSizeKb { get; set; }
}
