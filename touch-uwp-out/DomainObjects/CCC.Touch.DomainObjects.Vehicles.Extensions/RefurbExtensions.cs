using CCC.Touch.DomainObjects.TotalLoss.Types;

namespace CCC.Touch.DomainObjects.Vehicles.Extensions;

public static class RefurbExtensions
{
	public static string RefurbCodeToRefurbType(this string value)
	{
		switch (value)
		{
		case "MT":
			return TotalLossRefurbType.ATransmission.ToString();
		case "ME":
			return TotalLossRefurbType.AEngine.ToString();
		case "T":
			return TotalLossRefurbType.ATires.ToString();
		case "P":
			return TotalLossRefurbType.APaint.ToString();
		case "I":
			return TotalLossRefurbType.AInterior.ToString();
		case "MM":
		case "WH":
			return TotalLossRefurbType.Purchasable.ToString();
		case "RV":
			return TotalLossRefurbType.ARestorePrice.ToString();
		default:
			return TotalLossRefurbType.AFOption.ToString();
		}
	}
}
