using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public sealed class AlternatePartSettingsReferenceData : ConfigurableListBase, IKeyable<string>
{
	public string Key
	{
		get
		{
			Guard.RequireIsNotNullOrWhitespace(Code, "Code Is Required!");
			return Code;
		}
	}

	public string PromoteTag1 { get; set; }

	public string PromoteTag2 { get; set; }

	public string PromoteTag3 { get; set; }

	public string PromoteTag4 { get; set; }

	public string PromoteTag5 { get; set; }

	public string HideTag1 { get; set; }

	public string HideTag2 { get; set; }

	public string HideTag3 { get; set; }

	public string HideTag4 { get; set; }

	public string HideTag5 { get; set; }

	public new bool IsActive { get; set; }

	public string Code { get; set; }

	public override bool Equals(object obj)
	{
		if (!(obj is Referrer referrer))
		{
			return false;
		}
		return Id == referrer.Id;
	}

	public override int GetHashCode()
	{
		return Id.GetHashCode();
	}
}
