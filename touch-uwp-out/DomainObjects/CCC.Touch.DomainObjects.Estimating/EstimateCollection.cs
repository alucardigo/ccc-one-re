using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Estimating;

public sealed class EstimateCollection : List<Estimate>
{
	public EstimateCollection()
	{
	}

	public EstimateCollection(IEnumerable<Estimate> values)
		: base(values)
	{
	}
}
