using System.Globalization;

namespace CCC.Touch.DomainObjects.Engine;

public sealed class SFixedDecimal
{
	public enum SDecimalState
	{
		Normal,
		UndefinedState,
		NullState,
		NonNumberState
	}

	public enum RoundingType
	{
		Plain,
		Up,
		Down,
		Truncate
	}

	public const string SFD_NULL = "(null)";

	private const string SFD_NOTANUMBER = "(NaN)";

	private const int SFD_MAX_EXPONENT = 18;

	private const int SFD_MAX_DIGITS = 18;

	private const long SFD_MAX_MANTISSA = 999999999999999999L;

	private const long SFD_MIN_MANTISSA = -999999999999999999L;

	private long _mantissa;

	private short _exponent;

	private SDecimalState _state;

	public bool IsNumber => _state == SDecimalState.Normal;

	public static SFixedDecimal Null => new SFixedDecimal(0L, 0, SDecimalState.NullState);

	public static SFixedDecimal NonNumber => new SFixedDecimal(0L, 0, SDecimalState.NonNumberState);

	private static short MaxDigits => 18;

	public SFixedDecimal()
	{
		_state = SDecimalState.UndefinedState;
	}

	public SFixedDecimal(long mantissa, short exponent, SDecimalState state)
	{
		_mantissa = mantissa;
		_exponent = exponent;
		_state = state;
		validate();
	}

	public SFixedDecimal(long mantissa, short exponent)
	{
		_mantissa = mantissa;
		_exponent = exponent;
		_state = SDecimalState.Normal;
		validate();
	}

	public SFixedDecimal(SFixedDecimal dec)
	{
		_mantissa = dec._mantissa;
		_exponent = dec._exponent;
		_state = dec._state;
	}

	public SFixedDecimal(string value)
	{
		_exponent = 0;
		_state = SDecimalState.UndefinedState;
		if (value == null)
		{
			_state = SDecimalState.NullState;
			return;
		}
		string text = value;
		text = text.Trim();
		if (string.IsNullOrEmpty(text))
		{
			_state = SDecimalState.NullState;
			return;
		}
		text = text.Replace(",", "");
		int num = 1;
		switch (text[0])
		{
		case '+':
			num = 1;
			text = text.Remove(0, 1);
			break;
		case '-':
			num = -1;
			text = text.Remove(0, 1);
			break;
		}
		long num2 = 0L;
		short num3 = 0;
		short num4 = 0;
		string empty = string.Empty;
		bool flag = false;
		for (int i = 0; i < text.Length; i++)
		{
			char c = text[i];
			if (!flag && c == '.')
			{
				flag = true;
				continue;
			}
			if (char.IsDigit(c))
			{
				if (++num3 > 18)
				{
					_state = SDecimalState.NonNumberState;
					return;
				}
				if (flag)
				{
					num4++;
				}
				empty = c.ToString();
				num2 = num2 * 10 + int.Parse(empty, CultureInfo.CurrentCulture);
				continue;
			}
			_state = SDecimalState.NonNumberState;
			return;
		}
		_mantissa = num2 * num;
		_exponent = num4;
		_state = SDecimalState.Normal;
	}

	public static SFixedDecimal operator +(SFixedDecimal left, SFixedDecimal right)
	{
		return Add(left, right);
	}

	public static SFixedDecimal Add(SFixedDecimal left, SFixedDecimal right)
	{
		if (left._state == SDecimalState.NullState)
		{
			return right;
		}
		if (right._state == SDecimalState.NullState)
		{
			return left;
		}
		if (!left.IsNumber || !right.IsNumber)
		{
			return NonNumber;
		}
		short num = 0;
		long num2 = left._mantissa;
		long num3 = right._mantissa;
		if (left._exponent == right._exponent)
		{
			num = left._exponent;
		}
		else if (left._exponent > right._exponent)
		{
			num = left._exponent;
			short num4 = (short)(num - right._exponent);
			if (digits(right._mantissa) + num4 > 18)
			{
				return NonNumber;
			}
			num3 *= power10(num4);
		}
		else
		{
			num = right._exponent;
			short num5 = (short)(num - left._exponent);
			if (digits(left._mantissa) + num5 > 18)
			{
				return NonNumber;
			}
			num2 *= power10(num5);
		}
		return new SFixedDecimal(num2 + num3, num);
	}

	public static SFixedDecimal operator -(SFixedDecimal left, SFixedDecimal right)
	{
		return Subtract(left, right);
	}

	public static SFixedDecimal Subtract(SFixedDecimal left, SFixedDecimal right)
	{
		SFixedDecimal sFixedDecimal = new SFixedDecimal(right);
		sFixedDecimal._mantissa = -sFixedDecimal._mantissa;
		return left + sFixedDecimal;
	}

	public static SFixedDecimal operator *(SFixedDecimal left, SFixedDecimal right)
	{
		return Multiply(left, right);
	}

	public static SFixedDecimal Multiply(SFixedDecimal left, SFixedDecimal right)
	{
		if (left._state == SDecimalState.NullState)
		{
			return right;
		}
		if (right._state == SDecimalState.NullState)
		{
			return left;
		}
		if (!left.IsNumber || !right.IsNumber)
		{
			return NonNumber;
		}
		if (right._mantissa > 0)
		{
			if (left._mantissa > 999999999999999999L / right._mantissa)
			{
				return NonNumber;
			}
			if (left._mantissa < -999999999999999999L / right._mantissa)
			{
				return NonNumber;
			}
		}
		else if (right._mantissa < 0)
		{
			if (left._mantissa < 999999999999999999L / right._mantissa)
			{
				return NonNumber;
			}
			if (left._mantissa > -999999999999999999L / right._mantissa)
			{
				return NonNumber;
			}
		}
		long mantissa = left._mantissa * right._mantissa;
		short exponent = (short)(left._exponent + right._exponent);
		return new SFixedDecimal(mantissa, exponent);
	}

	public static SFixedDecimal operator /(SFixedDecimal left, SFixedDecimal right)
	{
		return Divide(left, right);
	}

	public static SFixedDecimal Divide(SFixedDecimal left, SFixedDecimal right)
	{
		if (right._state == SDecimalState.NullState)
		{
			return left;
		}
		if (!left.IsNumber || !right.IsNumber)
		{
			return NonNumber;
		}
		if (left._mantissa == 0L)
		{
			return left;
		}
		if (right._mantissa == 0L)
		{
			return NonNumber;
		}
		short num = (short)(MaxDigits - digits(left._mantissa));
		long num2 = left._mantissa;
		for (short num3 = 0; num3 < num; num3++)
		{
			num2 *= 10;
		}
		long num4 = divide(num2, right._mantissa, RoundingType.Plain);
		short num5 = (short)(left._exponent - right._exponent + num);
		if (num5 > 18)
		{
			short power = (short)(num5 - 18);
			num4 = divide(num4, power10(power), RoundingType.Plain);
			num5 = 18;
		}
		return new SFixedDecimal(num4, num5);
	}

	public static bool operator ==(SFixedDecimal left, SFixedDecimal right)
	{
		return left.Equals(right);
	}

	public static bool operator !=(SFixedDecimal left, SFixedDecimal right)
	{
		return !left.Equals(right);
	}

	public static int Compare(SFixedDecimal left, SFixedDecimal right)
	{
		long num = MAX_value(left._exponent, right._exponent);
		long num2 = left._mantissa * power10((short)(num - left._exponent));
		long num3 = right._mantissa * power10((short)(num - right._exponent));
		int result = 0;
		if (num2 < num3)
		{
			result = -1;
		}
		else if (num2 > num3)
		{
			result = 1;
		}
		return result;
	}

	public static bool operator <(SFixedDecimal left, SFixedDecimal right)
	{
		if (!left.IsNumber || !right.IsNumber)
		{
			return false;
		}
		if (Compare(left, right) == -1)
		{
			return true;
		}
		return false;
	}

	public static bool operator >(SFixedDecimal left, SFixedDecimal right)
	{
		if (!left.IsNumber || !right.IsNumber)
		{
			return false;
		}
		if (Compare(left, right) == 1)
		{
			return true;
		}
		return false;
	}

	public static bool operator <=(SFixedDecimal left, SFixedDecimal right)
	{
		if (!(left < right))
		{
			return left == right;
		}
		return true;
	}

	public static bool operator >=(SFixedDecimal left, SFixedDecimal right)
	{
		if (!(right < left))
		{
			return left == right;
		}
		return true;
	}

	public override int GetHashCode()
	{
		return base.GetHashCode();
	}

	public bool Equals(SFixedDecimal other)
	{
		if (_state != other._state)
		{
			return false;
		}
		if (_state != SDecimalState.Normal)
		{
			return true;
		}
		long num = MAX_value(_exponent, other._exponent);
		long num2 = _mantissa * power10((short)(num - _exponent));
		long num3 = other._mantissa * power10((short)(num - other._exponent));
		if (num2 != num3)
		{
			return false;
		}
		return true;
	}

	public override bool Equals(object obj)
	{
		if ((object)obj.GetType() != typeof(SFixedDecimal))
		{
			return false;
		}
		return Equals((SFixedDecimal)obj);
	}

	public override string ToString()
	{
		if (!IsNumber)
		{
			if (this == Null)
			{
				return "(null)";
			}
			return "(NaN)";
		}
		if (_exponent < 0)
		{
			return "(NaN)";
		}
		long num = power10(_exponent);
		if (num == 0L)
		{
			return "(NaN)";
		}
		long num2 = ABS_value(_mantissa) / num;
		num2 = ((_mantissa > 0) ? num2 : (-num2));
		long num3 = _mantissa - num2 * num;
		num3 = ((_mantissa > 0) ? num3 : (-num3));
		string empty = string.Empty;
		string text = string.Empty;
		if (_mantissa < 0)
		{
			text = "-";
			num2 = -num2;
		}
		text += "{0}";
		if (_exponent > 0)
		{
			string text2 = _exponent.ToString(CultureInfo.CurrentCulture);
			string text3 = ".{1:d";
			text3 += text2;
			text3 += "}";
			text += text3;
			return string.Format(CultureInfo.CurrentCulture, text, new object[2] { num2, num3 });
		}
		return string.Format(CultureInfo.CurrentCulture, text, new object[1] { num2 });
	}

	public static long ToInt(SFixedDecimal dec, RoundingType roundingType)
	{
		if (!dec.IsNumber)
		{
			return 0L;
		}
		if (dec._exponent < 0)
		{
			return 0L;
		}
		long mantissa = dec._mantissa;
		long denom = power10(dec._exponent);
		return divide(mantissa, denom, roundingType);
	}

	public static decimal ToDecimal(SFixedDecimal dec)
	{
		if (!dec.IsNumber)
		{
			return 0.0m;
		}
		if (dec._exponent < 0)
		{
			return 0.0m;
		}
		decimal num = dec._mantissa;
		decimal num2 = power10(dec._exponent);
		return num / num2;
	}

	public static SFixedDecimal From(decimal decValue, ushort decimals)
	{
		string text = ((ushort)MIN_value(decimals, 18L)).ToString(CultureInfo.CurrentCulture);
		string text2 = "f";
		text2 += text;
		return new SFixedDecimal(decValue.ToString(text2, CultureInfo.CurrentCulture));
	}

	public static SFixedDecimal From(decimal decValue)
	{
		return new SFixedDecimal(decValue.ToString(CultureInfo.CurrentCulture));
	}

	public void AssignFrom(SFixedDecimal source)
	{
		if (_state != SDecimalState.Normal || _exponent < 0)
		{
			_exponent = source._exponent;
			_mantissa = source._mantissa;
			_state = source._state;
		}
		else if (source._state == SDecimalState.Normal)
		{
			_state = SDecimalState.Normal;
			if (_exponent == source._exponent)
			{
				_mantissa = source._mantissa;
				return;
			}
			short num = (short)(_exponent - source._exponent);
			if (num > 0)
			{
				_mantissa = source._mantissa * power10(num);
			}
			else
			{
				_mantissa = divide(source._mantissa, power10((short)ABS_value(num)), RoundingType.Plain);
			}
			validate();
		}
		else
		{
			_state = source._state;
		}
	}

	private void validate()
	{
		if (_exponent < 0 || _exponent > 18 || _mantissa < -999999999999999999L || _mantissa > 999999999999999999L)
		{
			_state = SDecimalState.NonNumberState;
		}
	}

	private static long divide(long num, long denom, RoundingType roundingType)
	{
		if (denom == 0L)
		{
			return 0L;
		}
		long num2 = num;
		long num3 = denom;
		long num4 = 1L;
		if (num2 < 0)
		{
			num2 = -num;
			num4 = -num4;
		}
		if (num3 < 0)
		{
			num3 = -denom;
			num4 = -num4;
		}
		switch (roundingType)
		{
		default:
			return num4 * ((num2 + num3 / 2) / num3);
		case RoundingType.Up:
			return num4 * ((num2 - 1 + num3) / num3);
		case RoundingType.Down:
		case RoundingType.Truncate:
			return num4 * (num2 / num3);
		}
	}

	private static long power10(short power)
	{
		long num = 1L;
		if (power >= 0 && power <= 18)
		{
			for (short num2 = 0; num2 < power; num2++)
			{
				num *= 10;
			}
		}
		return num;
	}

	private static short digits(long value)
	{
		if (value == 0L)
		{
			return 1;
		}
		short num = 0;
		for (long num2 = ABS_value(value); num2 > 0; num2 /= 10)
		{
			num++;
		}
		return num;
	}

	private static long MAX_value(long value1, long value2)
	{
		if (value1 <= value2)
		{
			return value2;
		}
		return value1;
	}

	private static long MIN_value(long value1, long value2)
	{
		if (value1 >= value2)
		{
			return value2;
		}
		return value1;
	}

	private static long ABS_value(long value1)
	{
		if (value1 >= 0)
		{
			return value1;
		}
		return -value1;
	}
}
