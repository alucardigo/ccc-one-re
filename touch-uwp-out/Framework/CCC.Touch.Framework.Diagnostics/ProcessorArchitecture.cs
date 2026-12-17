namespace CCC.Touch.Framework.Diagnostics;

public enum ProcessorArchitecture : ushort
{
	Intel = 0,
	Mips = 1,
	Alpha = 2,
	Ppc = 3,
	Shx = 4,
	Arm = 5,
	IA64 = 6,
	Alpha64 = 7,
	Msil = 8,
	Amd64 = 9,
	IA32OnWin64 = 10,
	Unknown = ushort.MaxValue
}
