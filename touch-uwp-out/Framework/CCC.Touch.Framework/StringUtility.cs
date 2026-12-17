using System.Text;
using System.Text.RegularExpressions;

namespace CCC.Touch.Framework;

public static class StringUtility
{
	public static string GetUpperCaseMatches(Match match)
	{
		return match.Value.ToUpper();
	}

	public static string Truncate(string value, int maxLength)
	{
		if (string.IsNullOrEmpty(value) || value.Length <= maxLength)
		{
			return value;
		}
		return value.Substring(0, maxLength);
	}

	public static bool IsNullOrEmptyTrim(string input)
	{
		if (input != null)
		{
			return string.IsNullOrEmpty(input.Trim());
		}
		return true;
	}

	public static bool IsNullOrEmptyOrMinusSign(string input)
	{
		if (!string.IsNullOrEmpty(input))
		{
			return input == "-";
		}
		return true;
	}

	public static bool ContainsSafe(string input, string value)
	{
		return input?.Contains(value) ?? false;
	}

	public static string GetTrimmedString(string value)
	{
		return value?.Trim();
	}

	public static string GetEllipsedString(string value, int maxCharacters)
	{
		if (value.Length < maxCharacters)
		{
			return value;
		}
		return $"{value.Substring(0, maxCharacters - 1)}...";
	}

	public static string GetLikeEscapedString(string value)
	{
		string text = value;
		if (text == null)
		{
			return null;
		}
		text = text.Trim();
		text = text.Replace("[", "[[]");
		text = text.Replace("]", "[]]");
		text = text.Replace("_", "[_]");
		return text.Replace("%", "[%]");
	}

	public static string AppendWithComma(string original, string appendText)
	{
		if (!string.IsNullOrEmpty(original))
		{
			return original + ", " + appendText;
		}
		return appendText;
	}

	public static bool AppendWithComma(StringBuilder original, string appendText)
	{
		bool result = false;
		if (original.Length > 0)
		{
			original.Append(", ");
			result = true;
		}
		original.Append(appendText);
		return result;
	}

	public static string ToMixedCase(string value)
	{
		bool flag = true;
		string text = null;
		if (value != null)
		{
			text = string.Empty;
			string[] array = value.Split(' ');
			foreach (string obj in array)
			{
				string text2 = string.Empty;
				string text3 = obj;
				foreach (char c in text3)
				{
					text2 = ((text2.Length != 0) ? (text2 + char.ToLower(c)) : (text2 + char.ToUpper(c)));
				}
				if (flag)
				{
					flag = false;
					text += text2;
				}
				else
				{
					text = text + " " + text2;
				}
			}
		}
		return text;
	}
}
