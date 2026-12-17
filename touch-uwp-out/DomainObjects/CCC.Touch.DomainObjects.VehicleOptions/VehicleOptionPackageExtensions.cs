using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.VehicleOptions;

public static class VehicleOptionPackageExtensions
{
	public static List<VehicleOption> GetOptions(this VehicleOptionPackage vehicleOptionPackage)
	{
		List<VehicleOption> list = new List<VehicleOption>();
		for (int i = 0; i < vehicleOptionPackage.TotalIncludedOptions; i++)
		{
			list.Add(new VehicleOption
			{
				Code = vehicleOptionPackage.IncludedOptions.Substring(i * 2, 2),
				Type = VehicleOptionType.Unknown
			});
		}
		return list;
	}
}
