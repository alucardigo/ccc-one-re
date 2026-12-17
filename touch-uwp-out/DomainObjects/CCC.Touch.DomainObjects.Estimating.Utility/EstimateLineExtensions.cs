using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Parts;

namespace CCC.Touch.DomainObjects.Estimating.Utility;

public static class EstimateLineExtensions
{
	public static PartType? GetCCCPartType(this IEstimateLine line)
	{
		if (line.IsGlassPart ?? false)
		{
			return PartType.PAG;
		}
		EstimatePartType partType = line.PartType;
		EstimateOperationType lineOperation = line.LineOperation;
		if (partType == EstimatePartType.Oem && lineOperation == EstimateOperationType.Section)
		{
			return PartType.PAP;
		}
		if (partType == EstimatePartType.Blank && lineOperation == EstimateOperationType.Sublet)
		{
			return PartType.PAS;
		}
		return partType switch
		{
			EstimatePartType.Aftermarket => (PartType?)PartType.PAA, 
			EstimatePartType.Oem => PartType.PAN, 
			EstimatePartType.OptionalOem => PartType.PAND, 
			EstimatePartType.Reconditioned => PartType.PAM, 
			EstimatePartType.Recored => PartType.PAR, 
			EstimatePartType.Recycled => PartType.PAL, 
			EstimatePartType.Glass => PartType.PAG, 
			EstimatePartType.Sublet => PartType.PAS, 
			_ => null, 
		};
	}
}
