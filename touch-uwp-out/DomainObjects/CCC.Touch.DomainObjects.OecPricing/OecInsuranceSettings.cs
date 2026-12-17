using System;

namespace CCC.Touch.DomainObjects.OecPricing;

[Flags]
public enum OecInsuranceSettings
{
	None = 0,
	ExcludeVin = 1,
	ExcludeMileage = 2,
	ExcludeState = 4
}
