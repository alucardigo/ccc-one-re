using System;
using CCC.Touch.Framework.Exceptions;

namespace CCC.Touch.Framework;

public class CCCCommunicationException : CCCException
{
	public int? StatusCode { get; private set; }

	public CCCWebExceptionStatus? WebStatusCode { get; private set; }

	public bool SendToServer { get; private set; }

	public bool IsTimeout { get; private set; }

	public bool IsConnectionFailure { get; private set; }

	public CCCCommunicationException(int? httpStatusCode, CCCWebExceptionStatus? webStatusCode, bool isTimeout, bool isConnectionFailure, bool sendToServer)
		: base(string.Format("Communication Error\nHttpStatusCode: [{0}], WebStatusCode: [{1}]", new object[2] { httpStatusCode, webStatusCode }))
	{
		StatusCode = httpStatusCode;
		WebStatusCode = webStatusCode;
		IsTimeout = isTimeout;
		SendToServer = sendToServer;
		IsConnectionFailure = isConnectionFailure;
	}

	public CCCCommunicationException(int? httpStatusCode, CCCWebExceptionStatus? webStatusCode, bool isTimeout, bool isConnectionFailure, bool sendToServer, Exception ex)
		: base(string.Format("Communication Error\nHttpStatusCode: [{0}], WebStatusCode: [{1}]", new object[2] { httpStatusCode, webStatusCode }), ex)
	{
		StatusCode = httpStatusCode;
		WebStatusCode = webStatusCode;
		IsTimeout = isTimeout;
		SendToServer = sendToServer;
		IsConnectionFailure = isConnectionFailure;
	}
}
