using System;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects;

public static class RacedOperationExtensions
{
	public static RacegAssembly ToRacedAssembly(this RacedOperation racedOperation)
	{
		string text = racedOperation.Description;
		if (!string.IsNullOrEmpty(racedOperation.LocationID) && string.Compare(racedOperation.LocationID, "-", StringComparison.CurrentCultureIgnoreCase) != 0)
		{
			text = string.Format("{0} {1}", new object[2]
			{
				formatLocString(racedOperation.LocationID),
				text
			}).Trim();
		}
		return new RacegAssembly
		{
			Description = text,
			LaborHours = racedOperation.OperationHours,
			LaborType = getRacegLaborType(racedOperation.LaborType),
			RefinishHours = racedOperation.RefinishHours
		};
	}

	private static string formatLocString(string locId)
	{
		if (string.Compare(locId, RacedConstants.LTLOC, StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return RacedConstants.RACEDDESCLTLOC;
		}
		if (string.Compare(locId, RacedConstants.RTLOC, StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return RacedConstants.RACEDDESCRTLOC;
		}
		if (string.Compare(locId, RacedConstants.CTRLOC, StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return RacedConstants.RACEDDESCCTRLOC;
		}
		if (string.Compare(locId, RacedConstants.BOTHLOC, StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return RacedConstants.RACEDDESCBOTHLOC;
		}
		return string.Empty;
	}

	private static RacegLaborType? getRacegLaborType(string laborType)
	{
		return laborType switch
		{
			"M" => (RacegLaborType?)RacegLaborType.Mechanical, 
			"S" => RacegLaborType.Structural, 
			"-" => RacegLaborType.Body, 
			_ => null, 
		};
	}
}
