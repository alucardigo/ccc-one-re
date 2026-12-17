using System;

namespace CCC.Touch.Estimating.Services;

[Flags]
public enum CacheTypeFlags
{
	Reference = 1,
	Repairer = 2,
	RepairFacility = 4,
	All = Reference | Repairer | RepairFacility
}
