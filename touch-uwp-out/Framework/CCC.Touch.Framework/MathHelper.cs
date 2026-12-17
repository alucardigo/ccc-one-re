using System;
using System.Runtime.InteropServices;

namespace CCC.Touch.Framework;

public static class MathHelper
{
	[StructLayout(LayoutKind.Explicit)]
	private struct NanUnion
	{
		[FieldOffset(0)]
		internal double FloatingValue;

		[FieldOffset(0)]
		internal readonly ulong IntegerValue;
	}

	public static readonly double TwoPi = Math.PI * 2.0;

	public static bool IsNaN(this double value)
	{
		NanUnion nanUnion = new NanUnion
		{
			FloatingValue = value
		};
		ulong num = nanUnion.IntegerValue & 0xFFF0000000000000uL;
		if (num != 9218868437227405312L && num != 18442240474082181120uL)
		{
			return false;
		}
		return (nanUnion.IntegerValue & 0xFFFFFFFFFFFFFL) != 0;
	}

	public static bool IsGreaterThan(double left, double right)
	{
		if (left > right)
		{
			return !AreClose(left, right);
		}
		return false;
	}

	public static bool AreClose(double left, double right)
	{
		if (Math.Abs(left - right) < double.Epsilon)
		{
			return true;
		}
		double num = (Math.Abs(left) + Math.Abs(right) + 10.0) * 2.220446049250313E-16;
		double num2 = left - right;
		if (0.0 - num < num2)
		{
			return num > num2;
		}
		return false;
	}

	public static double Distance(double x1, double y1, double x2, double y2)
	{
		return Math.Sqrt(Math.Pow(x2 - x1, 2.0) + Math.Pow(y2 - y1, 2.0));
	}

	public static float Clamp(float value, float min, float max)
	{
		value = ((value > max) ? max : value);
		value = ((value < min) ? min : value);
		return value;
	}

	public static decimal Clamp(decimal value, decimal min, decimal max)
	{
		value = ((value > max) ? max : value);
		value = ((value < min) ? min : value);
		return value;
	}

	public static double Clamp(double value, double min, double max)
	{
		value = ((value > max) ? max : value);
		value = ((value < min) ? min : value);
		return value;
	}

	public static int Clamp(int value, int min, int max)
	{
		value = ((value > max) ? max : value);
		value = ((value < min) ? min : value);
		return value;
	}

	public static double ToRadians(double degrees)
	{
		return Math.PI / 180.0 * degrees;
	}

	public static double ToDegrees(double radians)
	{
		return 180.0 / Math.PI * radians;
	}
}
