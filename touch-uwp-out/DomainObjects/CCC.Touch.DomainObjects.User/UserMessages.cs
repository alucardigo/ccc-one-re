using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.User;

[DataContract]
public sealed class UserMessages
{
	[DataMember(Name = "ml")]
	public List<UserMessage> MessageList { get; set; }

	[DataMember(Name = "st")]
	public UserMessageSenderType? SenderType { get; set; }

	[DataMember(Name = "im")]
	public int InsuranceMessageCount { get; set; }

	[DataMember(Name = "cm")]
	public int CoworkerMessageCount { get; set; }

	[DataMember(Name = "cmc")]
	public int CustomerMessageCount { get; set; }

	[DataMember(Name = "sm")]
	public int SystemMessageCount { get; set; }

	public int TotalMessageCount => InsuranceMessageCount + CoworkerMessageCount + CustomerMessageCount + SystemMessageCount;

	public UserMessages()
	{
		MessageList = new List<UserMessage>();
	}
}
