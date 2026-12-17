using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Sip;

[DataContract]
public class SipOemRecallInfo
{
	[DataMember(Name = "lineNumber")]
	public string LineNumber { get; set; }

	[DataMember(Name = "campaignNumber")]
	public string CampaignNumber { get; set; }

	[DataMember(Name = "mfgCampaignNumber")]
	public string MfgCampaignNumber { get; set; }

	[DataMember(Name = "campaignDescription")]
	public string CampaignDescription { get; set; }

	[DataMember(Name = "components")]
	public string Components { get; set; }

	[DataMember(Name = "recallSubject")]
	public string RecallSubject { get; set; }

	[DataMember(Name = "recallDate")]
	public string RecallDateString { get; set; }

	[DataMember(Name = "recallStatus")]
	public string RecallStatus { get; set; }

	[DataMember(Name = "recallSummary")]
	public string RecallSummary { get; set; }

	[DataMember(Name = "safetyRisk")]
	public string SafetyRisk { get; set; }

	[DataMember(Name = "remedy")]
	public string Remedy { get; set; }

	[DataMember(Name = "notes")]
	public string Notes { get; set; }

	[DataMember(Name = "affectedVehInfo")]
	public List<SipOemRecallAffectedVehicle> AffectedVehicleInfo { get; set; }

	[DataMember(Name = "urlInfo")]
	public List<SipOemRecallUrl> UrlInfo { get; set; }

	public SipOemRecallInfo()
	{
		UrlInfo = new List<SipOemRecallUrl>();
	}
}
