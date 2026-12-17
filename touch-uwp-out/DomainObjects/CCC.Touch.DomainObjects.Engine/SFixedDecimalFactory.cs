namespace CCC.Touch.DomainObjects.Engine;

public static class SFixedDecimalFactory
{
	public static readonly SFixedDecimal OneZeroDecimal = new SFixedDecimal(0L, 1);

	public static readonly SFixedDecimal TwoZeroDecimal = new SFixedDecimal(0L, 2);

	public static readonly SFixedDecimal TwoZeroDecimalNullState = new SFixedDecimal(0L, 2, SFixedDecimal.SDecimalState.NullState);

	public static readonly SFixedDecimal SixZeroDecimal = new SFixedDecimal(0L, 6);

	public static readonly SFixedDecimal HundredForTwoDecimal = new SFixedDecimal(10000L, 2);

	public static readonly SFixedDecimal TenForOneDecimal = new SFixedDecimal(100L, 1);

	public static readonly SFixedDecimal HundredForFourDecimal = new SFixedDecimal(1000000L, 4);

	public static readonly SFixedDecimal ThousandForSixDecimal = new SFixedDecimal(1000000L, 4);

	public static SFixedDecimal CreateNullStateDecimal()
	{
		return new SFixedDecimal("(null)");
	}

	public static SFixedDecimal CreateOneZeroDecimal()
	{
		return new SFixedDecimal(0L, 1);
	}

	public static SFixedDecimal CreateTwoZeroDecimal()
	{
		return new SFixedDecimal(0L, 2);
	}

	public static SFixedDecimal CreateTwoZeroDecimalNullState()
	{
		return new SFixedDecimal(0L, 2, SFixedDecimal.SDecimalState.NullState);
	}

	public static SFixedDecimal CreateSixZeroDecimal()
	{
		return new SFixedDecimal(0L, 6);
	}

	public static SFixedDecimal CreateHundredForTwoDecimal()
	{
		return new SFixedDecimal(10000L, 2);
	}

	public static SFixedDecimal CreateTenForOneDecimal()
	{
		return new SFixedDecimal(100L, 1);
	}

	public static SFixedDecimal CreateHundredForFourDecimal()
	{
		return new SFixedDecimal(1000000L, 4);
	}

	public static SFixedDecimal CreateThousandForSixDecimal()
	{
		return new SFixedDecimal(100000000L, 6);
	}
}
