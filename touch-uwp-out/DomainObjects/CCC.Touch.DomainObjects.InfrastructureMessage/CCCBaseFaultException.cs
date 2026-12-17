using System;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Exceptions;

namespace CCC.Touch.DomainObjects.InfrastructureMessage;

public sealed class CCCBaseFaultException : CCCException
{
	public string ErrorMessage { get; private set; }

	public string ErrorCode { get; private set; }

	public CCCBaseFaultException(string serverErrorMessage, string serverErrorCode)
		: base(serverErrorMessage ?? $"BaseFault error occurred.\nStatus Code: [{serverErrorCode}]", ExceptionFactory.Create(400))
	{
		ErrorMessage = serverErrorMessage;
		ErrorCode = serverErrorCode;
	}

	public CCCBaseFaultException(string serverErrorMessage, string serverErrorCode, Exception ex)
		: base(serverErrorMessage ?? $"BaseFault error occurred.\nStatus Code: [{serverErrorCode}]", ExceptionFactory.Create(ex, 400))
	{
		ErrorMessage = serverErrorMessage;
		ErrorCode = serverErrorCode;
	}
}
