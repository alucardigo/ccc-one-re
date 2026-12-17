using System;
using System.Text;

namespace CCC.APD.Estimating.DomainObjects;

public static class MotorUtility
{
	public static string GetDescription(string desc1, string desc2, string desc3, string desc4)
	{
		StringBuilder stringBuilder = new StringBuilder(150);
		if (!string.IsNullOrEmpty(desc1) && string.Compare(desc1, "-", StringComparison.CurrentCulture) != 0)
		{
			stringBuilder.Append(desc1);
		}
		if (!string.IsNullOrEmpty(desc2) && string.Compare(desc2, "-", StringComparison.CurrentCulture) != 0)
		{
			stringBuilder.Append(" ").Append(desc2);
		}
		if (!string.IsNullOrEmpty(desc3) && string.Compare(desc3, "-", StringComparison.CurrentCulture) != 0)
		{
			stringBuilder.Append(" ").Append(desc3);
		}
		if (!string.IsNullOrEmpty(desc4) && string.Compare(desc4, "-", StringComparison.CurrentCulture) != 0)
		{
			stringBuilder.Append(" ").Append(desc4);
		}
		return stringBuilder.ToString().Trim();
	}
}
