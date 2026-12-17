using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Sip;

[DataContract]
public class SipOemRecallUrl
{
	[DataMember(Name = "urlType")]
	public string UrlType { get; set; }

	[DataMember(Name = "urlAddress")]
	public string UrlAddress { get; set; }

	[DataMember(Name = "urlDescription")]
	public string UrlDescription { get; set; }

	[DataMember(Name = "imageLength")]
	public int? ImageLength { get; set; }

	[DataMember(Name = "imageWidth")]
	public int? ImageWidth { get; set; }
}
