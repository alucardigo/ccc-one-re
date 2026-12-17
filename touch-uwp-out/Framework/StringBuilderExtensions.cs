using System;
using System.Text;

public static class StringBuilderExtensions
{
	public static void AppendFormatLine(this StringBuilder builder, string str, params object[] args)
	{
		builder.AppendFormat(str + Environment.NewLine, args);
	}
}
