using System;
using System.Text.RegularExpressions;

namespace CCC.Touch.Framework.Extensions;

public static class TextConverter
{
	public const string Tab = "\t";

	public const string LineFeed = "\n";

	public const string CarriageReturn = "\r";

	private static readonly Regex IsolatedLineFeed = new Regex("(?<!\r)\n", RegexOptions.None);

	private static readonly Regex IsolatedCarriageReturn = new Regex("\r(?!\n)", RegexOptions.None);

	private static readonly string NewLine = Environment.NewLine;

	public static string ToText(string value)
	{
		return ToText(value, normalizeNewLines: false, NewLine);
	}

	public static string ToText(string value, bool normalizeNewLines)
	{
		return ToText(value, normalizeNewLines, NewLine);
	}

	public static string ToText(string value, bool normalizeNewLines, string newlineReplacement)
	{
		if (value == null)
		{
			return string.Empty;
		}
		if (normalizeNewLines)
		{
			return IsolatedLineFeed.Replace(IsolatedCarriageReturn.Replace(value, newlineReplacement), newlineReplacement);
		}
		return value;
	}

	public static string ToText(string value, bool normalizeNewLines, string newlineReplacement, bool removeTabs)
	{
		if (value == null)
		{
			return string.Empty;
		}
		if (normalizeNewLines)
		{
			value = IsolatedLineFeed.Replace(IsolatedCarriageReturn.Replace(value, newlineReplacement), newlineReplacement);
		}
		if (removeTabs)
		{
			value = value.Replace("\t", " ");
		}
		return value;
	}

	public static string ToText(string value, bool trimInput, bool normalizeNewLines)
	{
		string text = ((trimInput && value != null) ? value.Trim() : value);
		if (string.IsNullOrEmpty(text))
		{
			return string.Empty;
		}
		if (normalizeNewLines)
		{
			return text.Replace(NewLine, "\n").Replace("\r", "\n");
		}
		return text;
	}

	public static string ToText(DateTime? value)
	{
		if (!value.HasValue)
		{
			return string.Empty;
		}
		return value.Value.ToString();
	}

	public static string ToText(DateTime? value, string format)
	{
		if (!value.HasValue)
		{
			return string.Empty;
		}
		return value.Value.ToString(format);
	}

	public static string ToText(bool? value)
	{
		if (!value.HasValue)
		{
			return string.Empty;
		}
		if (!value.Value)
		{
			return bool.FalseString;
		}
		return bool.TrueString;
	}

	public static string ToText(bool value, string trueText, string falseText)
	{
		if (value)
		{
			return trueText;
		}
		return falseText;
	}

	public static string ToText(int? value)
	{
		if (!value.HasValue)
		{
			return string.Empty;
		}
		return value.ToString();
	}

	public static string ToText(int? value, string format)
	{
		if (!value.HasValue)
		{
			return string.Empty;
		}
		return value.Value.ToString(format);
	}

	public static string ToText(long? value)
	{
		if (!value.HasValue)
		{
			return string.Empty;
		}
		return value.Value.ToString();
	}

	public static string ToText(long? value, string format)
	{
		if (!value.HasValue)
		{
			return string.Empty;
		}
		return value.Value.ToString(format);
	}

	public static string ToText(decimal? value)
	{
		if (!value.HasValue)
		{
			return string.Empty;
		}
		return value.Value.ToString();
	}

	public static string ToText(decimal? value, string format)
	{
		if (!value.HasValue)
		{
			return string.Empty;
		}
		return value.Value.ToString(format);
	}

	public static string ToText(decimal? value, IFormatProvider format)
	{
		if (!value.HasValue)
		{
			return string.Empty;
		}
		return value.Value.ToString(format);
	}

	public static string ToString(string value)
	{
		if (string.IsNullOrEmpty(value))
		{
			return null;
		}
		return value;
	}

	public static string ToString(string value, bool trimInput)
	{
		string text = ((trimInput && value != null) ? value.Trim() : value);
		if (string.IsNullOrEmpty(text))
		{
			return null;
		}
		return text;
	}

	public static string ToString(string value, bool trimInput, bool normalizeNewLines)
	{
		string text = ((trimInput && value != null) ? value.Trim() : value);
		if (string.IsNullOrEmpty(text))
		{
			return null;
		}
		if (normalizeNewLines)
		{
			return text.Replace(NewLine, "\n").Replace("\r", "\n");
		}
		return text;
	}

	public static bool ToBoolean(string value)
	{
		if (string.Compare(value, "TRUE", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return true;
		}
		if (string.Compare(value, "FALSE", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return false;
		}
		if (string.Compare(value, "Y", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return true;
		}
		if (string.Compare(value, "N", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return false;
		}
		if (string.Compare(value, "T", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return true;
		}
		if (string.Compare(value, "F", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return false;
		}
		if (string.Compare(value, "1", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return true;
		}
		if (string.Compare(value, "0", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return false;
		}
		return ToBoolean(value, bool.TrueString, bool.FalseString);
	}

	public static bool ToBoolean(string value, string trueText, string falseText)
	{
		if (value == null || trueText == null || falseText == null)
		{
			throw new CCCException(string.Format("Cannot convert text to boolean, because of a null parameter.  (Supplied value='{0}' TRUE='{1}', FALSE='{2}')", new object[3]
			{
				value ?? "NULL",
				trueText ?? "NULL",
				falseText ?? "NULL"
			}));
		}
		if (string.Compare(value, trueText, StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return true;
		}
		if (string.Compare(value, falseText, StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return false;
		}
		throw new CCCException("PROGRAMMING ERROR: Cannot convert textual value to boolean because the value does not match to the supplied textual options.  (Supplied value='" + value + "' TRUE='" + trueText + "', FALSE='" + falseText + "')");
	}

	public static DateTime? ToNullableDateTime(string value)
	{
		if (string.IsNullOrEmpty(value))
		{
			return null;
		}
		return DateTime.Parse(value);
	}

	public static bool? ToNullableBoolean(string value)
	{
		if (string.IsNullOrEmpty(value))
		{
			return null;
		}
		return bool.Parse(value);
	}

	public static bool TryParseBoolean(string value, out bool? convertedValue)
	{
		if (string.Compare(value, "TRUE", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			convertedValue = true;
			return true;
		}
		if (string.Compare(value, "FALSE", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			convertedValue = false;
			return true;
		}
		if (string.Compare(value, "Y", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			convertedValue = true;
			return true;
		}
		if (string.Compare(value, "N", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			convertedValue = false;
			return true;
		}
		if (string.Compare(value, "T", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			convertedValue = true;
			return true;
		}
		if (string.Compare(value, "F", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			convertedValue = false;
			return true;
		}
		if (string.Compare(value, "1", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			convertedValue = true;
			return true;
		}
		if (string.Compare(value, "0", StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			convertedValue = false;
			return true;
		}
		return TryParseBoolean(value, bool.TrueString, bool.FalseString, out convertedValue);
	}

	public static bool TryParseBoolean(string value, string trueText, string falseText, out bool? convertedValue)
	{
		if (trueText == null || falseText == null)
		{
			throw new CCCException(string.Format("Cannot convert text to boolean, because of a null parameter.  (Supplied value='{0}' TRUE='{1}', FALSE='{2}')", new object[3]
			{
				value ?? "NULL",
				trueText ?? "NULL",
				falseText ?? "NULL"
			}));
		}
		if (string.Compare(value, trueText, StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			convertedValue = true;
			return true;
		}
		if (string.Compare(value, falseText, StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			convertedValue = false;
			return true;
		}
		convertedValue = null;
		return false;
	}
}
