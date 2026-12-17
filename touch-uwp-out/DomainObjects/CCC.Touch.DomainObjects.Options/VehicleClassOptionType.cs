using System;

namespace CCC.Touch.DomainObjects.Options;

[Flags]
public enum VehicleClassOptionType
{
	NotAvailable = 1,
	UserChange = 2,
	Predominant = 4,
	Available = 8,
	Standard = 0x10,
	None = 0x20,
	Package1 = 0x40,
	Package2 = 0x80
}
