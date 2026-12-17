using System.Collections.Generic;
using System.Linq;
using CCC.Touch.Framework;

namespace CCC.Touch.DomainObjects.Estimating;

public static class EstimateManagementReportCollectionExtensions
{
	public static void Increment(this List<EstimateManagementReportInfo> list, EstimatePartType partType)
	{
		EstimateManagementReportAccessType accessType;
		switch (partType)
		{
		case EstimatePartType.Aftermarket:
			accessType = EstimateManagementReportAccessType.AftermarketSelection;
			break;
		case EstimatePartType.Reconditioned:
			accessType = EstimateManagementReportAccessType.ReconditionSelection;
			break;
		case EstimatePartType.OptionalOem:
			accessType = EstimateManagementReportAccessType.OptionalOEMSelection;
			break;
		case EstimatePartType.Recycled:
			accessType = EstimateManagementReportAccessType.RecycledPartSelection;
			break;
		default:
			throw new CCCEnumSwitchException(partType);
		}
		EstimateManagementReportInfo estimateManagementReportInfo = list.FirstOrDefault((EstimateManagementReportInfo x) => x.AlternateDataType == accessType);
		if (estimateManagementReportInfo == null)
		{
			estimateManagementReportInfo = new EstimateManagementReportInfo
			{
				AlternateDataType = accessType,
				Result = 0
			};
			list.Add(estimateManagementReportInfo);
		}
		estimateManagementReportInfo.Result++;
	}

	public static int GetManagementReportCount(this IEnumerable<EstimateManagementReportInfo> list, EstimatePartType partType)
	{
		int num = 0;
		EstimateManagementReportAccessType accessType;
		switch (partType)
		{
		case EstimatePartType.Aftermarket:
			accessType = EstimateManagementReportAccessType.AftermarketSelection;
			break;
		case EstimatePartType.Reconditioned:
			accessType = EstimateManagementReportAccessType.ReconditionSelection;
			break;
		case EstimatePartType.OptionalOem:
			accessType = EstimateManagementReportAccessType.OptionalOEMSelection;
			break;
		case EstimatePartType.Recycled:
			accessType = EstimateManagementReportAccessType.RecycledPartSelection;
			break;
		default:
			throw new CCCEnumSwitchException(partType);
		}
		EstimateManagementReportInfo estimateManagementReportInfo = list.FirstOrDefault((EstimateManagementReportInfo x) => x.AlternateDataType == accessType);
		if (estimateManagementReportInfo == null)
		{
			return 0;
		}
		return estimateManagementReportInfo.Result ?? 0;
	}
}
