using System;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Workfile;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class WorkfileNote
{
	private const string CustomerMessageLineText = "Customer Message: ";

	private const string ConversationGuidLineText = "Conv GUID: ";

	private string _text;

	private WorkfileNoteType _type;

	[DataMember(Name = "id")]
	public long? Id { get; set; }

	[DataMember(Name = "w")]
	public string WorkfileId { get; set; }

	[DataMember(Name = "c")]
	public bool IsCritical { get; set; }

	[DataMember(Name = "n")]
	public DateTime CreatedDateTime { get; set; }

	[DataMember(Name = "u")]
	public int CreatedByUserID { get; set; }

	[DataMember(Name = "d")]
	public string CreatedByDisplayName { get; set; }

	[DataMember(Name = "t")]
	public string Text
	{
		get
		{
			return _text;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("Text", text, 1, 2000);
			_text = text;
		}
	}

	[DataMember(Name = "tw")]
	public string TextWithoutUserMessageHeader
	{
		get
		{
			if (!string.IsNullOrEmpty(Text) && Text.Contains("Conv GUID: ") && Text.Contains("Customer Message: "))
			{
				return Text.Substring(Text.IndexOf("Customer Message: ") + "Customer Message: ".Length + 2);
			}
			return Text;
		}
	}

	public WorkfileNoteType Type
	{
		get
		{
			return _type;
		}
		set
		{
			Guard.RequireIsNotNull(value, "Type");
			_type = value;
		}
	}
}
