using System;
using System.Text;
using CCC.Touch.Framework.Diagnostics.Tracing;

namespace CCC.Touch.Framework.Diagnostics;

public sealed class ConcreteTracer : ITracer
{
	public static readonly ConcreteTracer Instance = new ConcreteTracer();

	public void Critical(Exception ex)
	{
		Guard.Require<ArgumentNullException>(ex != null, "ex");
		TracerEventSource.Instance.Critical(getFormattedString(ex, string.Empty, new object[0]));
	}

	public void Critical(Exception ex, string message, params object[] args)
	{
		Guard.Require<ArgumentNullException>(message != null, "message");
		TracerEventSource.Instance.Critical(getFormattedString(ex, message, args));
	}

	public void Error(string message, params object[] args)
	{
		Guard.Require<ArgumentNullException>(message != null, "message");
		TracerEventSource.Instance.Error(getFormattedString(null, message, args));
	}

	public void Error(Exception ex)
	{
		Guard.Require<ArgumentNullException>(ex != null, "ex");
		if (ErrorRoutingStrategy.IsServerTraceRequired(ex))
		{
			TracerEventSource.Instance.Error(getFormattedString(ex, string.Empty, new object[0]));
		}
		else
		{
			TracerEventSource.Instance.ClientOnlyError(getFormattedString(ex, string.Empty, new object[0]));
		}
	}

	public void Error(Exception ex, string message, params object[] args)
	{
		Guard.Require<ArgumentNullException>(message != null, "message");
		if (ErrorRoutingStrategy.IsServerTraceRequired(ex))
		{
			TracerEventSource.Instance.Error(getFormattedString(ex, message, args));
		}
		else
		{
			TracerEventSource.Instance.ClientOnlyError(getFormattedString(ex, message, args));
		}
	}

	public void Warn(Exception ex)
	{
		Guard.Require<ArgumentNullException>(ex != null, "ex");
		TracerEventSource.Instance.Warn(getFormattedString(ex, string.Empty, new object[0]));
	}

	public void Warn(Exception ex, string message, params object[] args)
	{
		Guard.Require<ArgumentNullException>(message != null, "message");
		TracerEventSource.Instance.Warn(getFormattedString(ex, message, args));
	}

	public void Warn(string message, params object[] args)
	{
		Guard.Require<ArgumentNullException>(message != null, "message");
		TracerEventSource.Instance.Warn(getFormattedString(null, message, args));
	}

	public void Verbose(string message, params object[] args)
	{
		Guard.Require<ArgumentNullException>(message != null, "message");
		TracerEventSource.Instance.Verbose(getFormattedString(null, message, args));
	}

	public void Info(string message, params object[] args)
	{
		Guard.Require<ArgumentNullException>(message != null, "message");
		TracerEventSource.Instance.Info(getFormattedString(null, message, args));
	}

	public void Debug(string message, params object[] args)
	{
		Guard.Require<ArgumentNullException>(message != null, "message");
	}

	private string getFormattedString(Exception ex, string message, object[] args)
	{
		StringBuilder stringBuilder = new StringBuilder();
		if (!string.IsNullOrEmpty(message))
		{
			if (args == null || args.Length == 0)
			{
				stringBuilder.Append(message);
			}
			else
			{
				stringBuilder.AppendFormat(message, args);
			}
		}
		if (ex != null)
		{
			if (stringBuilder.Length > 0)
			{
				stringBuilder.Append(Environment.NewLine).Append(Environment.NewLine);
			}
			stringBuilder.Append(ex);
		}
		return stringBuilder.ToString();
	}
}
