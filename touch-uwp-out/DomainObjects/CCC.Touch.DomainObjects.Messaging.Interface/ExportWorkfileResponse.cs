using System.Collections.Generic;
using CCC.Touch.DomainObjects.Isv;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class ExportWorkfileResponse
{
	public List<IsvProcessingError> Errors { get; set; }

	public ExportWorkfileResponse()
	{
		Errors = new List<IsvProcessingError>();
	}
}
