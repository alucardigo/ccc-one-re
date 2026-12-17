using System;
using System.Text.RegularExpressions;

namespace CCC.Touch.Framework.Extensions;

public static class StringExtensions
{
	private static readonly string _newLine = Environment.NewLine;

	private static readonly Regex _isolatedLineFeed = new Regex("(?<!\r)\n", RegexOptions.None);

	private static readonly Regex _isolatedCarriageReturn = new Regex("\r(?!\n)", RegexOptions.None);

	public static string Normalize(this string value)
	{
		return value.Normalize(_newLine);
	}

	public static string Normalize(this string value, string newlineReplacement)
	{
		if (value == null)
		{
			return string.Empty;
		}
		return _isolatedLineFeed.Replace(_isolatedCarriageReturn.Replace(value, newlineReplacement), newlineReplacement);
	}
}
