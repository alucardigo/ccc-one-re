using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Contacts;

public sealed class ContactAgeRange : ConfigurableListBase, IKeyable<int>
{
	public override int? Id { get; set; }

	public string AgeRangeName => Name;

	int IKeyable<int>.Key
	{
		get
		{
			Guard.RequireIsNotNull(Id, "ID");
			return Id.Value;
		}
	}

	public override bool Equals(object obj)
	{
		if (!(obj is ContactAgeRange contactAgeRange))
		{
			return false;
		}
		return Id == contactAgeRange.Id;
	}

	public override int GetHashCode()
	{
		return base.GetHashCode();
	}
}
