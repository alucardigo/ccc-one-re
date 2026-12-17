using System;
using System.Collections;
using System.Globalization;

namespace CCC.Touch.Framework.Collections;

public sealed class Comparer : IComparer
{
	public static readonly Comparer Default = new Comparer(CultureInfo.CurrentCulture);

	public static readonly Comparer DefaultInvariant = new Comparer(CultureInfo.InvariantCulture);

	private readonly CompareInfo _compareInfo;

	public Comparer(CultureInfo culture)
	{
		if (culture == null)
		{
			throw new ArgumentNullException("culture");
		}
		_compareInfo = culture.CompareInfo;
	}

	public int Compare(object a, object b)
	{
		if (a == b)
		{
			return 0;
		}
		if (a == null)
		{
			return -1;
		}
		if (b == null)
		{
			return 1;
		}
		if (_compareInfo != null)
		{
			string text = a as string;
			string text2 = b as string;
			if (text != null && text2 != null)
			{
				return _compareInfo.Compare(text, text2);
			}
		}
		if (a is IComparable comparable)
		{
			return comparable.CompareTo(b);
		}
		throw new ArgumentException("At least one argument must implement IComparable");
	}
}
