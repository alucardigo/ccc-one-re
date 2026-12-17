using CCC.Touch.Framework.Utility;

namespace CCC.Touch.DomainObjects;

public static class StandardVehicleUtility
{
	public const int AvidIdThreshold = 400000;

	public const int AvidModelCodeThreshold = 46655;

	public static bool isLegacyModelCode(string modelCode)
	{
		bool result = false;
		if (modelCode == null)
		{
			return result;
		}
		if (ValueEncoder.Base36.DecodeToInt32(modelCode) <= 46655)
		{
			result = true;
		}
		return result;
	}

	public static bool isLegacyId(string standardVehicleId)
	{
		bool result = false;
		if (standardVehicleId == null)
		{
			return result;
		}
		if (ValueEncoder.Base36.DecodeToInt32(standardVehicleId) <= 400000)
		{
			result = true;
		}
		return result;
	}
}
