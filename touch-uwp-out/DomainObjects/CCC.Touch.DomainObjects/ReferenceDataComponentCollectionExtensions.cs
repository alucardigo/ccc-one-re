using System.Collections.Generic;

namespace CCC.Touch.DomainObjects;

public static class ReferenceDataComponentCollectionExtensions
{
	public static void Merge(this ReferenceDataComponentCollection originalSet, List<ReferenceDataComponent> mergeList)
	{
		originalSet.RemoveWhere((ReferenceDataComponent originalComponent) => mergeList.Exists((ReferenceDataComponent mergeComponent) => originalComponent.ShortName == mergeComponent.ShortName));
		originalSet.UnionWith(mergeList);
	}
}
