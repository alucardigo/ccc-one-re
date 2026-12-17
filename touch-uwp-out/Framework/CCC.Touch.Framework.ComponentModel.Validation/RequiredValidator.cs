namespace CCC.Touch.Framework.ComponentModel.Validation;

public class RequiredValidator : Validator
{
	public bool AllowEmptyStrings { get; set; }

	public RequiredValidator()
		: base(() => "{0} is required.")
	{
	}

	public override bool IsValid(object value)
	{
		if (value == null)
		{
			return false;
		}
		string text = value.ToString();
		if (text.Length <= 0)
		{
			if (string.IsNullOrEmpty(text))
			{
				return AllowEmptyStrings;
			}
			return false;
		}
		return true;
	}
}
