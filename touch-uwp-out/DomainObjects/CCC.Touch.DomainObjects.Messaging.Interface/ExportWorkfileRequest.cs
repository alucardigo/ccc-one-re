using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class ExportWorkfileRequest
{
	public int WorkfileId { get; set; }

	public List<int> IsvAppVersionIds { get; set; }

	public ExportWorkfileRequest()
	{
		IsvAppVersionIds = new List<int>();
	}
}
