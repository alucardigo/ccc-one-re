using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public sealed class Referrer : ConfigurableListBase, IKeyable<int>
{
	private string _description;

	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			Guard.AssertIsValidString("Description", value, 0, 128);
			_description = value;
		}
	}

	public int Key
	{
		get
		{
			Guard.RequireIsNotNull(Id, "ID");
			return Id.Value;
		}
	}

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
