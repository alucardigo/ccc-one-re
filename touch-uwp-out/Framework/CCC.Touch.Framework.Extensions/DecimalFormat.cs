namespace CCC.Touch.Framework.Extensions;

public enum DecimalFormat
{
	UseAsIs,
	RemoveTrailingZeros,
	RemoveTrailingZerosIfChanged,
	FixedOneDecimal,
	FixedTwoDecimals,
	FixedTwoDecimalsIfChanged,
	FixedFourDecimals,
	ZeroFixedOneDecimalElseRemoveTrailingZeros,
	ZeroFixedOneDecimalElseUseAsIs,
	ZeroFixedOneDecimalElseFixedTwoDecimals,
	ZeroFixedTwoDecimalElseUseAsIs,
	CommaNoDecimals
}
