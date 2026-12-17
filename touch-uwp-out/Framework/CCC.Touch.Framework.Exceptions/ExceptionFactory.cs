using System;
using System.Text.RegularExpressions;

namespace CCC.Touch.Framework.Exceptions;

public static class ExceptionFactory
{
	private static readonly Regex HttpStatusCodeRegex = new Regex("([a-zA-Z: ]*)([0-9]+)([ \\(\\)\\w]*)", RegexOptions.IgnoreCase);

	public static Exception Create(int httpStatusCode)
	{
		return create(httpStatusCode, null);
	}

	public static Exception Create(string message, int httpStatusCode)
	{
		return new CCCException(message, create(httpStatusCode, null));
	}

	public static Exception Create(Exception ex, int httpStatusCode)
	{
		return create(httpStatusCode, null, ex);
	}

	public static Exception Create(string message, int httpStatusCode, Exception ex)
	{
		return new CCCException(message, create(httpStatusCode, null, ex));
	}

	private static Exception create(int? httpStatusCode, CCCWebExceptionStatus? webStatusCode, Exception innerException = null)
	{
		bool num = httpStatusCode.HasValue && httpStatusCode == 401;
		bool flag = isTimeoutError(httpStatusCode, webStatusCode);
		bool flag2 = sendToServer(httpStatusCode, webStatusCode);
		bool flag3 = isConnectionFailureError(httpStatusCode, webStatusCode);
		if (num)
		{
			if (innerException != null)
			{
				return new CCCAuthorizationException(innerException);
			}
			return new CCCAuthorizationException();
		}
		if (flag | flag3)
		{
			if (innerException != null)
			{
				return new CCCCommunicationException(httpStatusCode, webStatusCode, flag, flag3, flag2, innerException);
			}
			return new CCCCommunicationException(httpStatusCode, webStatusCode, flag, flag3, flag2);
		}
		string message = string.Format("Error occurred while messaging the server.  HttpStatusCode: [{0}], WebStatusCode: [{1}]", new object[2] { httpStatusCode, webStatusCode });
		if (innerException != null)
		{
			return new CCCException(message, innerException);
		}
		return new CCCException(message);
	}

	private static bool sendToServer(int? httpStatusCode, CCCWebExceptionStatus? webStatusCode)
	{
		if (httpStatusCode.HasValue)
		{
			if (httpStatusCode != 504)
			{
				return httpStatusCode != 408;
			}
			return false;
		}
		if (webStatusCode.HasValue)
		{
			if (webStatusCode != CCCWebExceptionStatus.RequestCanceled && webStatusCode != CCCWebExceptionStatus.NameResolutionFailure)
			{
				return webStatusCode != CCCWebExceptionStatus.ConnectFailure;
			}
			return false;
		}
		return true;
	}

	private static bool isTimeoutError(int? webStatus, CCCWebExceptionStatus? webStatusCode)
	{
		if (webStatus.HasValue)
		{
			if (webStatus != 504)
			{
				return webStatus == 408;
			}
			return true;
		}
		if (webStatusCode.HasValue)
		{
			return webStatusCode == CCCWebExceptionStatus.RequestCanceled;
		}
		return false;
	}

	private static bool isConnectionFailureError(int? httpStatusCode, CCCWebExceptionStatus? webStatusCode)
	{
		if (!httpStatusCode.HasValue)
		{
			if (webStatusCode != CCCWebExceptionStatus.SendFailure && webStatusCode != CCCWebExceptionStatus.ReceiveFailure && webStatusCode != CCCWebExceptionStatus.ConnectFailure)
			{
				return webStatusCode == CCCWebExceptionStatus.NameResolutionFailure;
			}
			return true;
		}
		return false;
	}
}
