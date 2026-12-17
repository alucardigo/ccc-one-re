using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public sealed class CustomCarrier : ConfigurableListBase, IKeyable<int>
{
	public override int? Id { get; set; }

	int IKeyable<int>.Key
	{
		get
		{
			Guard.RequireIsNotNull(Id, "ID");
			return Id.Value;
		}
	}
}
