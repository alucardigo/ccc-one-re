using CCC.Touch.DomainObjects.Workfile;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public class WorkfileLoadCompletedMessage : AsyncMessageBase
{
	public WorkfileDocument WorkfileDocument { get; private set; }

	public WorkfileLoadCompletedMessage(object sender, WorkfileDocument workfileDocument)
		: base(sender)
	{
		Guard.RequireIsNotNull(workfileDocument, "workfileDocument");
		WorkfileDocument = workfileDocument;
	}
}
