using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.CorrespondenceForm;

public class FormDataListItemComparer : IEqualityComparer<CorrespondenceFormDataListItem>
{
	public bool Equals(CorrespondenceFormDataListItem x, CorrespondenceFormDataListItem y)
	{
		return x.MapId == y.MapId;
	}

	public int GetHashCode(CorrespondenceFormDataListItem obj)
	{
		return obj.GetHashCode();
	}
}
