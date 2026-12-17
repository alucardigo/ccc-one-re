using System.Threading.Tasks;

namespace CCC.Touch.Framework.Patterns.Factory;

public interface IFactory<TResult, in TConstructionParameters> where TConstructionParameters : ConstructionParameters
{
	Task<TResult> CreateAsync(TConstructionParameters parameters);
}
