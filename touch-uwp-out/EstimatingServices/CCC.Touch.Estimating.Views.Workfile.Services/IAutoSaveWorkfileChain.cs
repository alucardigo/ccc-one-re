using CCC.Touch.DomainObjects.Workfile.AutoSave;
using CCC.Touch.Framework.Patterns.Chaining;

namespace CCC.Touch.Estimating.Views.Workfile.Services;

public interface IAutoSaveWorkfileChain : IChain<AutoSaveWorkfileChainState>
{
}
