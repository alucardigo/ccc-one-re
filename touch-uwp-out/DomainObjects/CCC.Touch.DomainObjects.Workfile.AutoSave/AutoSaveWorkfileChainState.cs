using CCC.Touch.Framework.Patterns.Chaining;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.DomainObjects.Workfile.AutoSave;

public sealed class AutoSaveWorkfileChainState : ChainStateBase
{
	public WorkfileDocument Document { get; set; }

	public WorkfileDocumentMetadata MetaDocument { get; set; }

	public AutoSaveWorkfileChainState(IContainer container)
		: base(container)
	{
	}
}
