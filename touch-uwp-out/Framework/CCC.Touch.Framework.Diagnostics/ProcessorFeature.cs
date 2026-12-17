namespace CCC.Touch.Framework.Diagnostics;

public enum ProcessorFeature : uint
{
	_3DNowInstructionsAvailable = 7u,
	ChannelsEnabled = 16u,
	CompareExchangeDouble = 2u,
	CompareExchange128 = 14u,
	Compare64Exchange128 = 15u,
	FloatingPointEmulated = 1u,
	FloatingPointPrecisionErrata = 0u,
	MmxInstructionsAvailable = 3u,
	NxEnabled = 12u,
	PaeEnabled = 9u,
	RdtscInstructionAvailable = 8u,
	SecondLevelAddressTranslation = 20u,
	Sse3InstructionsAvailable = 13u,
	VirtFirmwareEnabled = 21u,
	XmmiInstructionsAvailable = 6u,
	Xmmi64InstructionsAvailable = 10u,
	XsaveEnabled = 17u
}
