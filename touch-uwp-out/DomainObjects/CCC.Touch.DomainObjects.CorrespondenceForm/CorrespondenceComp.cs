using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.CorrespondenceForm;

public class CorrespondenceComp
{
	public string ClaimMessageList { get; private set; }

	public List<CorrespondenceFormData> FormList { get; private set; }

	public CorrespondenceComp()
	{
		FormList = new List<CorrespondenceFormData>();
	}
}
