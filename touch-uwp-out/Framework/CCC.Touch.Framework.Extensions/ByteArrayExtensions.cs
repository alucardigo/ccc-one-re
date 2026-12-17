using System.Text;

namespace CCC.Touch.Framework.Extensions;

public static class ByteArrayExtensions
{
	public static string AsString(this byte[] data)
	{
		if (data == null)
		{
			return null;
		}
		return new string(Encoding.UTF8.GetChars(data));
	}

	public static string AsHex(this byte[] bytes, bool upperCase = false)
	{
		StringBuilder stringBuilder = new StringBuilder(bytes.Length * 2);
		for (int i = 0; i < bytes.Length; i++)
		{
			stringBuilder.Append(bytes[i].ToString(upperCase ? "X2" : "x2"));
		}
		return stringBuilder.ToString();
	}
}
