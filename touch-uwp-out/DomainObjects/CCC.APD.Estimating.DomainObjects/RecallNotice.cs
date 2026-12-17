using System;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public class RecallNotice
{
	private string _nhtsaCampaignID;

	private string _noticeDescription;

	[IgnoreDataMember]
	public string AffectedVehiclesDisplay
	{
		get
		{
			if (!AffectedVehicles.HasValue)
			{
				return new string('0', 8);
			}
			return AffectedVehicles.ToString().PadLeft(8, '0');
		}
	}

	[DataMember(Name = "id")]
	public string NhtsaCampaignID
	{
		get
		{
			return _nhtsaCampaignID;
		}
		set
		{
			Guard.AssertIsValidString("NhtsaCampaignID", value, 1, 9);
			_nhtsaCampaignID = value;
		}
	}

	[DataMember(Name = "av")]
	public int? AffectedVehicles { get; set; }

	[DataMember(Name = "dt")]
	public DateTime? NoticeDate { get; set; }

	[DataMember(Name = "d")]
	public string NoticeDescription
	{
		get
		{
			return _noticeDescription;
		}
		set
		{
			Guard.AssertIsValidString("NoticeDescription", value, 1);
			_noticeDescription = value;
		}
	}
}
