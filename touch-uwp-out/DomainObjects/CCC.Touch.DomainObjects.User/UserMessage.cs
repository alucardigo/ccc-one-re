using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.Serialization;
using System.Text;

namespace CCC.Touch.DomainObjects.User;

[DataContract]
public sealed class UserMessage
{
	[DataMember(Name = "mi")]
	public long? MessageId { get; set; }

	[DataMember(Name = "cg")]
	public Guid? ConversationGuid { get; set; }

	[DataMember(Name = "r")]
	public List<UserData> Recipients { get; set; }

	[DataMember(Name = "su")]
	public int SenderUserId { get; set; }

	[DataMember(Name = "sw")]
	public int? SenderWorkerId { get; set; }

	[DataMember(Name = "sd")]
	public string SenderDisplayName { get; set; }

	[DataMember(Name = "cd")]
	public DateTime CreatedDateTime { get; set; }

	[DataMember(Name = "mt")]
	public string MessageText { get; set; }

	[DataMember(Name = "cu")]
	public string ContentUrl { get; set; }

	[DataMember(Name = "cf")]
	public string ContentFollowUrl { get; set; }

	[DataMember(Name = "cx")]
	public string ContentXml { get; set; }

	[DataMember(Name = "ig")]
	public bool IsGlobal { get; set; }

	[DataMember(Name = "is")]
	public bool IsSender { get; set; }

	[DataMember(Name = "rd")]
	public DateTime? ReadDateTime { get; set; }

	[DataMember(Name = "st")]
	public UserMessageSenderType? SenderType { get; set; }

	public bool IsCustomerMessage
	{
		get
		{
			UserMessageSenderType? senderType = SenderType;
			if (senderType != UserMessageSenderType.Customer || !senderType.HasValue || 1 == 0)
			{
				UserMessageSenderType? senderType2 = SenderType;
				if (senderType2 != UserMessageSenderType.Carwise || !senderType2.HasValue || 1 == 0)
				{
					if (!string.IsNullOrEmpty(MessageText))
					{
						return MessageText.Contains("Customer Message: ");
					}
					return false;
				}
			}
			return true;
		}
	}

	public long? WorkfileId
	{
		get
		{
			if (!string.IsNullOrEmpty(MessageText) && MessageText.Contains("Repair Order ID: "))
			{
				string messageText = MessageText;
				string[] separator = new string[1] { "\n" };
				int options = 0;
				string[] array = messageText.Split(separator, (StringSplitOptions)options);
				foreach (string text in array)
				{
					if (text.Contains("Repair Order ID: "))
					{
						string s = text.Split(new string[1] { "Repair Order ID: " }, StringSplitOptions.None)[1];
						long result = 0L;
						if (long.TryParse(s, out result))
						{
							return result;
						}
					}
				}
			}
			return null;
		}
	}

	public string MessageTextWithoutHeader
	{
		get
		{
			if (!string.IsNullOrEmpty(MessageText) && MessageText.Contains("Customer Message: "))
			{
				return MessageText.Substring(MessageText.IndexOf("Customer Message: ") + "Customer Message: ".Length + 2);
			}
			return MessageText;
		}
	}

	public string MessageTextWithNoHeader
	{
		get
		{
			if (!string.IsNullOrEmpty(MessageText) && MessageText.Contains("Customer Message: "))
			{
				return MessageText.Substring(MessageText.IndexOf("Customer Message: ") + "Customer Message: ".Length).SafeTrim();
			}
			return MessageText;
		}
	}

	public string VehicleOwnerText
	{
		get
		{
			if (!string.IsNullOrEmpty(MessageText) && MessageText.Contains("Vehicle Owner: "))
			{
				string messageText = MessageText;
				string[] separator = new string[1] { "\n" };
				int options = 0;
				string[] array = messageText.Split(separator, (StringSplitOptions)options);
				foreach (string text in array)
				{
					if (text.Contains("Vehicle Owner: "))
					{
						return text.Split(new string[1] { "Vehicle Owner: " }, StringSplitOptions.None)[1];
					}
				}
			}
			return string.Empty;
		}
	}

	public string MessageTextWithoutId
	{
		get
		{
			if (string.IsNullOrEmpty(MessageText) || !MessageText.Contains("Repair Order ID: "))
			{
				return MessageText;
			}
			string[] array = MessageText.Split(new string[1] { "\n" }, StringSplitOptions.None);
			if (!repairOrderNumberExists())
			{
				array = array.Where((string x) => !x.Contains("Repair Order Number: ")).ToArray();
			}
			StringBuilder stringBuilder = new StringBuilder();
			string[] array2 = array;
			foreach (string text in array2)
			{
				if (!text.Contains("Repair Order ID: ") && !text.Contains("Conv GUID: "))
				{
					stringBuilder.AppendLine(text);
				}
			}
			return stringBuilder.ToString();
		}
	}

	public UserMessage()
	{
		ConversationGuid = Guid.NewGuid();
		CreatedDateTime = DateTime.Now;
		Recipients = new List<UserData>();
	}

	private bool repairOrderNumberExists()
	{
		if (!MessageText.Contains("Repair Order Number: "))
		{
			return false;
		}
		return MessageText.Split(new string[1] { "\n" }, StringSplitOptions.None).First((string x) => x.Contains("Repair Order Number: ")).Length != "Repair Order Number: ".Length;
	}
}
