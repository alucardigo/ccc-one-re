using System;
using System.Linq;
using System.Text;
using System.Text.RegularExpressions;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Utility;

public sealed class ValueEncoder
{
	public static ValueEncoder BaseShortUrl = new ValueEncoder("23456789abcdefghijkmnopqrstuvwxyzABCDEFGHJKLMNPQRSTUVWXYZ");

	public static ValueEncoder Base36 = new ValueEncoder("0123456789abcdefghijklmnopqrstuvwxyz", ignoreCase: true);

	private readonly string _alphabet;

	private readonly bool _ignoreCase;

	private static Regex _regex;

	private static readonly string[] _profanity = new string[49]
	{
		"anal", "anus", "ass", "balls", "bastard", "bitch", "biatch", "blowjob", "boner", "bugger",
		"butt", "clitoris", "cock", "coon", "crap", "cunt", "damn", "dick", "dildo", "dyke",
		"fag", "fellatio", "fuck", "fudgepacker", "hell", "homo", "jerk", "jizz", "labia", "nigger",
		"nigga", "penis", "piss", "prick", "pussy", "queer", "scrotum", "sex", "shit", "sh1t",
		"slut", "smegma", "spunk", "tit", "turd", "twat", "vagina", "wank", "whore"
	};

	private static Regex Regex
	{
		get
		{
			if (_regex == null)
			{
				_regex = new Regex("(?i)" + string.Join("|", _profanity));
			}
			return _regex;
		}
	}

	private ValueEncoder(string alphabet, bool ignoreCase = false)
	{
		Guard.AssertIsValidString("alphabet", alphabet, 1);
		_alphabet = alphabet;
		_ignoreCase = ignoreCase;
	}

	public string Encode(string value)
	{
		byte[] bytes = Encoding.UTF8.GetBytes(value);
		return Encode(bytes);
	}

	public string Encode(byte[] value)
	{
		ulong value2 = BitConverter.ToUInt64(value, 0);
		return Encode(value2);
	}

	public string Encode(Guid value)
	{
		byte[] array = value.ToByteArray();
		byte[] value2 = array.Take(array.Length / 2).ToArray();
		byte[] value3 = array.Skip(array.Length / 2).ToArray();
		ulong value4 = BitConverter.ToUInt64(value2, 0);
		ulong value5 = BitConverter.ToUInt64(value3, 0);
		string text = Encode(value4);
		string text2 = Encode(value5);
		return text + text2;
	}

	public string Encode(ulong value)
	{
		string text = "";
		ulong num = (ulong)_alphabet.Length;
		while (value != 0)
		{
			ulong value2 = value % num;
			value = Convert.ToUInt64(value / num);
			text = _alphabet[Convert.ToInt32(value2)] + text;
		}
		if (Regex.IsMatch(text))
		{
			throw new CCCException($"Short code could not be generated for value [{value}]");
		}
		return text;
	}

	public string Encode(uint value)
	{
		string text = "";
		int length = _alphabet.Length;
		while (value != 0)
		{
			long value2 = value % length;
			value = Convert.ToUInt32(value / length);
			text = _alphabet[Convert.ToInt32(value2)] + text;
		}
		if (Regex.IsMatch(text))
		{
			throw new CCCException($"Short code could not be generated for value [{value}]");
		}
		return text;
	}

	public string DecodeToString(string value)
	{
		byte[] array = DecodeToByteArray(value);
		return Encoding.UTF8.GetString(array, 0, array.Length);
	}

	public byte[] DecodeToByteArray(string value)
	{
		return BitConverter.GetBytes(DecodeToUInt64(value));
	}

	public Guid DecodeToGuid(string value)
	{
		Guard.AssertIsValidString("value", value, 2);
		char[] source = value.ToCharArray();
		char[] value2 = source.Take(value.Length / 2).ToArray();
		char[] value3 = source.Skip(value.Length / 2).ToArray();
		ulong value4 = DecodeToUInt64(new string(value2));
		ulong value5 = DecodeToUInt64(new string(value3));
		byte[] bytes = BitConverter.GetBytes(value4);
		byte[] bytes2 = BitConverter.GetBytes(value5);
		byte[] array = new byte[bytes.Length + bytes2.Length];
		bytes.CopyTo(array, 0);
		bytes2.CopyTo(array, bytes.Length);
		return new Guid(array);
	}

	public int DecodeToInt32(string value)
	{
		Guard.AssertIsValidString("value", value, 1);
		int num = 0;
		int num2 = 1;
		while (value.Length > 0)
		{
			string text = value.Substring(value.Length - 1);
			num += num2 * _alphabet.IndexOf(_ignoreCase ? text.ToLower() : text);
			num2 *= _alphabet.Length;
			value = value.Substring(0, value.Length - 1);
		}
		return num;
	}

	public long DecodeToInt64(string value)
	{
		Guard.AssertIsValidString("value", value, 1);
		long num = 0L;
		long num2 = 1L;
		while (value.Length > 0)
		{
			string text = value.Substring(value.Length - 1);
			num += num2 * _alphabet.IndexOf(_ignoreCase ? text.ToLower() : text);
			num2 *= _alphabet.Length;
			value = value.Substring(0, value.Length - 1);
		}
		return num;
	}

	public ulong DecodeToUInt64(string value)
	{
		Guard.AssertIsValidString("value", value, 1);
		ulong num = 0uL;
		ulong num2 = 1uL;
		while (value.Length > 0)
		{
			string text = value.Substring(value.Length - 1);
			num += (ulong)((long)num2 * (long)_alphabet.IndexOf(_ignoreCase ? text.ToLower() : text));
			num2 *= (ulong)_alphabet.Length;
			value = value.Substring(0, value.Length - 1);
		}
		return num;
	}
}
