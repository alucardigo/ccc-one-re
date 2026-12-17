using System.Collections.Generic;
using CCC.APD.Estimating.DomainObjects;

namespace CCC.Touch.DomainObjects;

public class RecallNoticeCollection : List<RecallNotice>
{
	public RecallNoticeCollection()
	{
	}

	public RecallNoticeCollection(IEnumerable<RecallNotice> value)
		: base(value)
	{
	}
}
