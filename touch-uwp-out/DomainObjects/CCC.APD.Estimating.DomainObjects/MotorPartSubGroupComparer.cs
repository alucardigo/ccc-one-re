using System.Collections.Generic;

namespace CCC.APD.Estimating.DomainObjects;

public sealed class MotorPartSubGroupComparer : IEqualityComparer<MotorPart>
{
	public bool Equals(MotorPart x, MotorPart y)
	{
		if (x.GroupID == y.GroupID && x.GroupOrder == y.GroupOrder && x.SubGroupID == y.SubGroupID)
		{
			return x.SubGroupOrder == y.SubGroupOrder;
		}
		return false;
	}

	public int GetHashCode(MotorPart obj)
	{
		return $"{obj.GroupID}-{obj.GroupOrder}-{obj.SubGroupID}-{obj.SubGroupOrder}".GetHashCode();
	}
}
