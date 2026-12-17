using System;
using System.Text;

namespace CCC.Touch.DomainObjects.Estimating;

public static class EstimateLineNoteUtility
{
	private const int MaxPartnerLineIdentifierLength = 36;

	private const string PartnerLineIdentifierDelimeter = "^|^";

	private const string PartnerSupplierInfoDelimeter = "=+|@~=";

	private const string PartnerSupplierInfoLineBreakDelimeter = "..(*)!~";

	private const string PromoPricingNoteDelimeter = "=-|@+=";

	public static string AppendPromoPricingNote(string notes, string promoPricingNote, bool includeDelimeter = true)
	{
		string text = notes ?? string.Empty;
		if (string.IsNullOrEmpty(promoPricingNote))
		{
			return notes;
		}
		if (text.Contains(promoPricingNote + "=-|@+="))
		{
			return notes;
		}
		if (text.Contains(promoPricingNote))
		{
			text = text.Replace(promoPricingNote, string.Empty);
		}
		StringBuilder stringBuilder = new StringBuilder(text);
		if (includeDelimeter)
		{
			stringBuilder.Insert(0, promoPricingNote + "=-|@+=");
		}
		else
		{
			stringBuilder.Insert(0, promoPricingNote);
		}
		return stringBuilder.ToString().Trim();
	}

	public static string PrependPromoPricingNoteForView(string notes, string promoPricingNote)
	{
		string value = notes ?? string.Empty;
		if (promoPricingNote.IsNullOrWhiteSpace())
		{
			return notes;
		}
		return new StringBuilder(promoPricingNote + Environment.NewLine).Append(value).ToString();
	}

	public static string RemovePromoPricingNote(string notes)
	{
		bool flag = false;
		string text = notes ?? string.Empty;
		int num = text.IndexOf("=-|@+=");
		if (num >= 0)
		{
			text = text.Substring(num + "=-|@+=".Length).Trim();
			flag = true;
		}
		if (!flag)
		{
			return notes;
		}
		return text;
	}

	public static bool TryParsePromoPricingNote(string notes, out string promoPricingNote)
	{
		string text = notes ?? string.Empty;
		promoPricingNote = string.Empty;
		bool result = false;
		int num = text.IndexOf("=-|@+=");
		if (num >= 0)
		{
			promoPricingNote = text.Substring(0, num);
			result = true;
		}
		return result;
	}

	public static string AppendPartnerInformation(string notes, string partnerLineIdentifier, string[] partnerSupplierInfo)
	{
		bool flag = false;
		StringBuilder stringBuilder = new StringBuilder(notes ?? string.Empty);
		if (!string.IsNullOrEmpty(partnerLineIdentifier))
		{
			stringBuilder.Append("^|^").Append(partnerLineIdentifier);
			flag = true;
		}
		if (partnerSupplierInfo != null && partnerSupplierInfo.Length != 0)
		{
			StringBuilder stringBuilder2 = new StringBuilder();
			foreach (string value in partnerSupplierInfo)
			{
				if (stringBuilder2.Length > 0)
				{
					stringBuilder2.Append("..(*)!~");
				}
				stringBuilder2.Append(value);
			}
			stringBuilder.Append("=+|@~=").Append(stringBuilder2);
			flag = true;
		}
		if (!flag)
		{
			return notes;
		}
		return stringBuilder.ToString();
	}

	public static string RemovePartnerInformation(string notes)
	{
		bool flag = false;
		string text = notes ?? string.Empty;
		int num = text.LastIndexOf("=+|@~=");
		if (num >= 0)
		{
			text.Substring(num, text.Length - num);
			text = text.Substring(0, num);
			flag = true;
		}
		num = text.LastIndexOf("^|^");
		if (num >= 0 && text.Substring(num, text.Length - num).Length <= 36 + "^|^".Length)
		{
			text = text.Substring(0, num);
			flag = true;
		}
		if (!flag)
		{
			return notes;
		}
		return text;
	}

	public static bool TryParsePartnerInformation(string notes, out string partnerLineIdentifier, out string[] partnerSupplierInfoList)
	{
		bool result = false;
		string text = notes ?? string.Empty;
		partnerLineIdentifier = null;
		partnerSupplierInfoList = new string[0];
		int num = text.LastIndexOf("=+|@~=");
		if (num >= 0)
		{
			string text2 = text.Substring(num, text.Length - num);
			text = text.Substring(0, num);
			text2 = text2.Replace("=+|@~=", string.Empty);
			partnerSupplierInfoList = text2.Split(new string[1] { "..(*)!~" }, StringSplitOptions.None);
			result = true;
		}
		num = text.LastIndexOf("^|^");
		if (num >= 0)
		{
			partnerLineIdentifier = text.Substring(num, text.Length - num);
			if (partnerLineIdentifier.Length <= 36 + "^|^".Length)
			{
				partnerLineIdentifier = partnerLineIdentifier.Replace("^|^", string.Empty);
				result = true;
			}
		}
		return result;
	}
}
