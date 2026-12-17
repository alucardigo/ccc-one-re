using System.Collections.Generic;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.ReferenceData;

public sealed class RecycledPartDescriptionItemMap : List<RecycledPartDescriptionItem>
{
	private Dictionary<short, string> _lookup;

	public bool TryGetValue(short pnc, out string value)
	{
		if (_lookup == null)
		{
			_lookup = new Dictionary<short, string>();
			IEnumerableExtensions.ForEach(this, (RecycledPartDescriptionItem x) =>
			{
				_lookup.Add(x.Pnc, x.Description);
			});
		}
		return _lookup.TryGetValue(pnc, out value);
	}
}
