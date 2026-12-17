using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.Options;
using CCC.Touch.DomainObjects.VehicleOptions;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects;

public static class StandardVehicleOptionsExtensions
{
	public static StandardVehicleOptionCollection GetAllOptions(this StandardVehicleOptions standardVehicleOptions)
	{
		StandardVehicleOptionCollection standardVehicleOptionCollection = new StandardVehicleOptionCollection();
		if (standardVehicleOptions != null)
		{
			for (int i = 0; i < standardVehicleOptions.TotalOptions; i++)
			{
				standardVehicleOptionCollection.Add(new VehicleOption
				{
					Code = standardVehicleOptions.StandardOptions.Substring(i * 3, 2),
					Type = EnumUtility.FromDisplayShortName<VehicleOptionType>(standardVehicleOptions.StandardOptions.Substring(i * 3 + 2, 1))
				});
			}
		}
		return standardVehicleOptionCollection;
	}

	public static string GetStandardOptionString(this StandardVehicleOptions standardVehicleOptions)
	{
		List<string> list = new List<string>();
		if (standardVehicleOptions != null)
		{
			for (int i = 0; i < standardVehicleOptions.TotalOptions; i++)
			{
				if (string.Compare(standardVehicleOptions.StandardOptions.Substring(i * 3 + 2, 1), "S", StringComparison.CurrentCultureIgnoreCase) == 0)
				{
					list.Add(standardVehicleOptions.StandardOptions.Substring(i * 3, 2));
				}
			}
		}
		return string.Join(",", list);
	}
}
