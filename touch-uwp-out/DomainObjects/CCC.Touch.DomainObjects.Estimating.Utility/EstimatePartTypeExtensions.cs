namespace CCC.Touch.DomainObjects.Estimating.Utility;

public static class EstimatePartTypeExtensions
{
	public static string GetOecPartType(this EstimatePartType partType)
	{
		string result = string.Empty;
		switch (partType)
		{
		case EstimatePartType.Aftermarket:
			result = "AM";
			break;
		case EstimatePartType.Recycled:
			result = "SALV";
			break;
		case EstimatePartType.OptionalOem:
			result = "Unknown";
			break;
		case EstimatePartType.Reconditioned:
			result = "REMAN";
			break;
		default:
			result = "Unknown";
			break;
		case EstimatePartType.Oem:
			break;
		}
		return result;
	}
}
