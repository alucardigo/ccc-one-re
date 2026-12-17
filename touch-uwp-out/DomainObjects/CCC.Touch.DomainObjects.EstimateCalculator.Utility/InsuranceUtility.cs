using System;

namespace CCC.Touch.DomainObjects.EstimateCalculator.Utility;

public static class InsuranceUtility
{
	public static bool IsMapfre(string carrierCode)
	{
		return string.Compare("AW", carrierCode, StringComparison.CurrentCultureIgnoreCase) == 0;
	}

	public static bool IsNationwide(string carrierCode)
	{
		return string.Compare("NA", carrierCode, StringComparison.CurrentCultureIgnoreCase) == 0;
	}

	public static bool IsStateFarmAssignment(AssignmentType assignmentType, string carrierCode)
	{
		if (assignmentType == AssignmentType.External)
		{
			return string.Compare("SF", carrierCode, StringComparison.CurrentCultureIgnoreCase) == 0;
		}
		return false;
	}

	public static bool IsAllstateAssignment(AssignmentType assignmentType, string carrierCode)
	{
		if (assignmentType == AssignmentType.External)
		{
			return string.Compare("AL", carrierCode, StringComparison.CurrentCultureIgnoreCase) == 0;
		}
		return false;
	}

	public static bool IsStateFarm(string carrierCode)
	{
		return string.Compare("SF", carrierCode, StringComparison.CurrentCultureIgnoreCase) == 0;
	}

	public static bool IsHiRoad(string carrierCode)
	{
		return string.Compare(carrierCode, "HIRD") == 0;
	}

	public static bool PrintQrCodeInEstimateReportForSF(string companyCode)
	{
		return companyCode.Equals("SF", StringComparison.CurrentCultureIgnoreCase);
	}
}
