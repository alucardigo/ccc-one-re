using System.Threading.Tasks;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Rules;

public sealed class TotalLossThresholdRules
{
	public TotalLossThresholdCollection TotalLossThresholdCollection { get; set; }

	public TotalLossThreshold DefaultThreshold { get; set; }

	public TotalLossThresholdRules()
	{
		TotalLossThresholdCollection = new TotalLossThresholdCollection();
	}

	public Task<TotalLossThresholdRules> CloneAsync()
	{
		return SerializedClone.CreateAsync(this);
	}
}
