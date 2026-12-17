using System;
using System.Collections.Generic;
using System.Linq;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.Exceptions;

public static class ExceptionExensions
{
	private const int InnerExceptionDepthSearchMaximum = 64;

	private static readonly List<Type> frameworkExceptionTypes = new List<Type>();

	public static bool IsCommunicationException(this Exception exception, Func<Exception, int> queryWebException, out int webStatusCode)
	{
		webStatusCode = queryWebException(exception);
		CCCCommunicationException ex = exception.FirstOrDefault<CCCCommunicationException>();
		bool flag = ex != null;
		if (flag || webStatusCode == 0)
		{
			if (ex != null)
			{
				webStatusCode = ((int?)ex.WebStatusCode) ?? webStatusCode;
			}
			return flag;
		}
		if (!WebStatusCodes.IsTrustFailure(webStatusCode))
		{
			return webStatusCode == 15;
		}
		return true;
	}

	public static bool IsAuthorizationException(this Exception exception)
	{
		return exception.FirstOrDefault<CCCAuthorizationException>() != null;
	}

	public static bool IsContainerDisposedException(this Exception exception)
	{
		if (exception is InvalidOperationException)
		{
			return exception.Message.Contains("Container is disposed");
		}
		return false;
	}

	private static bool IsFrameworkException(Exception exception)
	{
		bool flag = frameworkExceptionTypes.Contains(((object)exception).GetType());
		bool flag2 = false;
		if (exception.InnerException != null)
		{
			flag2 = frameworkExceptionTypes.Contains(((object)exception.InnerException).GetType());
		}
		return flag | flag2;
	}

	public static Exception GetRootException(this Exception exception)
	{
		Exception ex = exception;
		try
		{
			while (true)
			{
				if (ex == null)
				{
					ex = exception;
					break;
				}
				if (IsFrameworkException(ex))
				{
					ex = ex.InnerException;
					continue;
				}
				break;
			}
		}
		catch (Exception)
		{
			ex = exception;
		}
		return ex;
	}

	public static bool TryFind<T>(this Exception ex, out T foundException) where T : Exception
	{
		Type typeFromHandle = typeof(T);
		int num = 0;
		for (Exception ex2 = ex; ex2 != null; ex2 = ex2.InnerException)
		{
			if ((object)((object)ex2).GetType() == typeFromHandle || TypeExtensions.IsSubclassOf(((object)ex2).GetType(), typeFromHandle))
			{
				foundException = ex2 as T;
				return true;
			}
			if (++num >= 64)
			{
				break;
			}
		}
		foundException = null;
		return false;
	}

	public static T FirstOrDefault<T>(this Exception exception) where T : class
	{
		return getFirstException(typeof(T), exception) as T;
	}

	public static bool TryGetAll(this Exception exception, Type exceptionType, out Exception[] foundExceptions)
	{
		IEnumerable<Exception> allExceptions = getAllExceptions(exceptionType, exception);
		foundExceptions = allExceptions.Reverse().ToArray();
		return foundExceptions.Length != 0;
	}

	public static bool TryGetFirst(this Exception exception, Type exceptionType, out Exception foundException)
	{
		foundException = getFirstException(exceptionType, exception);
		return foundException != null;
	}

	public static bool TryGetLast(this Exception exception, Type exceptionType, out Exception foundException)
	{
		foundException = getLastException(exceptionType, exception);
		return foundException != null;
	}

	private static IEnumerable<Exception> getAllExceptions(Type exceptionType, Exception exception)
	{
		if (exception == null)
		{
			return new List<Exception>();
		}
		List<Exception> list = new List<Exception>(getAllExceptions(exceptionType, exception.InnerException));
		if ((object)((object)exception).GetType() == exceptionType || TypeExtensions.IsSubclassOf(((object)exception).GetType(), exceptionType))
		{
			list.Add(exception);
		}
		return list;
	}

	private static Exception getFirstException(Type exceptionType, Exception exception)
	{
		if (exception == null)
		{
			return null;
		}
		if ((object)((object)exception).GetType() == exceptionType || TypeExtensions.IsSubclassOf(((object)exception).GetType(), exceptionType))
		{
			Exception firstException = getFirstException(exceptionType, exception.InnerException);
			if (firstException != null)
			{
				return firstException;
			}
			return exception;
		}
		return getFirstException(exceptionType, exception.InnerException);
	}

	private static Exception getLastException(Type exceptionType, Exception exception)
	{
		if (exception == null)
		{
			return null;
		}
		if ((object)((object)exception).GetType() == exceptionType || TypeExtensions.IsSubclassOf(((object)exception).GetType(), exceptionType))
		{
			return exception;
		}
		return getLastException(exceptionType, exception.InnerException);
	}
}
