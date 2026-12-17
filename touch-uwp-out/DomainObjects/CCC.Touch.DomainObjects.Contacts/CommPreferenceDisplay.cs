using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Contacts;

public class CommPreferenceDisplay
{
	private const string DisplayFormatString = "{0} - {1}";

	public byte? CallPhoneIndex { get; set; }

	public CommPreferenceType CommPreferenceType { get; set; }

	public string Display => getDisplay();

	public string Value { get; set; }

	public CommPreferenceDisplay()
	{
	}

	public CommPreferenceDisplay(CommPreferenceType commPreferenceType, string value)
		: this(commPreferenceType, value, null)
	{
	}

	public CommPreferenceDisplay(CommPreferenceType commPreferenceType, string value, byte? callPhoneIndex)
	{
		CommPreferenceType = commPreferenceType;
		Value = value;
		CallPhoneIndex = callPhoneIndex;
	}

	public override bool Equals(object obj)
	{
		if (!(obj is CommPreferenceDisplay commPreferenceDisplay))
		{
			return false;
		}
		if (CommPreferenceType == commPreferenceDisplay.CommPreferenceType && Value == commPreferenceDisplay.Value)
		{
			return CallPhoneIndex == commPreferenceDisplay.CallPhoneIndex;
		}
		return false;
	}

	public override int GetHashCode()
	{
		return ((17 * 31 + CommPreferenceType.GetHashCode()) * 31 + (Value ?? string.Empty).GetHashCode()) * 31 + (CallPhoneIndex ?? 0).GetHashCode();
	}

	private string getDisplay()
	{
		return string.Format("{0} - {1}", new object[2]
		{
			CommPreferenceType.GetDisplayName(),
			(CommPreferenceType == CommPreferenceType.Email) ? Value : getFormattedFullNumber()
		});
	}

	private string getFormattedFullNumber()
	{
		string text = string.Empty;
		if (string.IsNullOrEmpty(Value))
		{
			return string.Empty;
		}
		if (Value.Length >= 10)
		{
			text = string.Format("({0}) {1}-{2}", new object[3]
			{
				Value.Substring(0, 3),
				Value.Substring(3, 3),
				Value.Substring(6, 4)
			});
			if (Value.Length > 10)
			{
				return string.Format("{0} x{1}", new object[2]
				{
					text,
					Value.Substring(10)
				});
			}
		}
		else if (Value.Length == 7)
		{
			text = string.Format("{0}-{1}", new object[2]
			{
				Value.Substring(0, 3),
				Value.Substring(3, 4)
			});
		}
		return text;
	}
}
