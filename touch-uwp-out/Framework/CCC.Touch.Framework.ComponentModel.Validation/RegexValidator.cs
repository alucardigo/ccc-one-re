using System;
using System.Globalization;
using System.Text.RegularExpressions;

namespace CCC.Touch.Framework.ComponentModel.Validation;

public class RegexValidator : Validator
{
	public string Pattern { get; private set; }

	private Regex Regex { get; set; }

	public RegexValidator(string pattern)
		: base(() => "The field {0} must match the regular expression '{1}'")
	{
		Pattern = pattern;
	}

	public override bool IsValid(object value)
	{
		setupRegex();
		string text = Convert.ToString(value, CultureInfo.CurrentCulture);
		if (string.IsNullOrEmpty(text))
		{
			return true;
		}
		Match match = Regex.Match(text);
		if (match.Success && match.Index == 0)
		{
			return match.Length == text.Length;
		}
		return false;
	}

	public override string FormatErrorMessage(string name)
	{
		setupRegex();
		if (!IsCustomErrorMessageSet)
		{
			return string.Format(ErrorMessageString, new object[2] { name, Pattern });
		}
		return string.Format(ErrorMessage, new object[1] { name });
	}

	private void setupRegex()
	{
		if (Regex == null)
		{
			if (string.IsNullOrEmpty(Pattern))
			{
				throw new InvalidOperationException("The pattern must be set to a valid regular expression.");
			}
			Regex = new Regex(Pattern);
		}
	}
}
