using System.Collections.Generic;

namespace CCC.APD.Estimating.DomainObjects;

public sealed class MotorPartGroupComparer : IEqualityComparer<MotorPart>
{
	public bool Equals(MotorPart x, MotorPart y)
	{
		if (x.GroupID == y.GroupID)
		{
			return x.GroupOrder == y.GroupOrder;
		}
		return false;
	}

	public int GetHashCode(MotorPart obj)
	{
		return string.Format("{0}-{1}", new object[2] { obj.GroupID, obj.GroupOrder }).GetHashCode();
	}
}
