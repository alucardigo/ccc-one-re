using System;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Estimating.Services.Analytics;

internal static class AnalyticsEventBuilderValidation
{
	internal static void ValidateValueType(object value)
	{
		Guard.RequireIsNotNull(value, "value");
		Type type = value.GetType();
		if ((object)type != typeof(string) && (object)type != typeof(byte) && (object)type != typeof(sbyte) && (object)type != typeof(short) && (object)type != typeof(ushort) && (object)type != typeof(int) && (object)type != typeof(uint) && (object)type != typeof(long) && (object)type != typeof(ulong) && (object)type != typeof(float) && (object)type != typeof(double) && (object)type != typeof(decimal) && (object)type != typeof(byte?) && (object)type != typeof(sbyte?) && (object)type != typeof(short?) && (object)type != typeof(ushort?) && (object)type != typeof(int?) && (object)type != typeof(uint?) && (object)type != typeof(long?) && (object)type != typeof(ulong?) && (object)type != typeof(float?) && (object)type != typeof(double?) && (object)type != typeof(decimal?))
		{
			throw new Exception($"Unsupported type {type.Name}. Value must be a string or number type.");
		}
	}
}
