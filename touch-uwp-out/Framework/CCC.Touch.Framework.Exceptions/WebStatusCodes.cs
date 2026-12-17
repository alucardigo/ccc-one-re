namespace CCC.Touch.Framework.Exceptions;

public static class WebStatusCodes
{
	public const int Unknown = 0;

	public const int CertificateCommonNameIsIncorrect = 1;

	public const int CertificateExpired = 2;

	public const int CertificateContainsErrors = 3;

	public const int CertificateRevoked = 4;

	public const int CertificateIsInvalid = 5;

	public const int ServerUnreachable = 6;

	public const int Timeout = 7;

	public const int ErrorHttpInvalidServerResponse = 8;

	public const int ConnectionAborted = 9;

	public const int ConnectionReset = 10;

	public const int Disconnected = 11;

	public const int HttpToHttpsOnRedirection = 12;

	public const int HttpsToHttpOnRedirection = 13;

	public const int CannotConnect = 14;

	public const int HostNameNotResolved = 15;

	public const int OperationCanceled = 16;

	public const int RedirectFailed = 17;

	public const int UnexpectedStatusCode = 18;

	public const int UnexpectedRedirection = 19;

	public const int UnexpectedClientError = 20;

	public const int UnexpectedServerError = 21;

	public const int Continue = 100;

	public const int SwitchingProtocols = 101;

	public const int OK = 200;

	public const int Created = 201;

	public const int Accepted = 202;

	public const int NonAuthoritativeInformation = 203;

	public const int NoContent = 204;

	public const int ResetContent = 205;

	public const int PartialContent = 206;

	public const int Ambiguous = 300;

	public const int MultipleChoices = 300;

	public const int Moved = 301;

	public const int MovedPermanently = 301;

	public const int Found = 302;

	public const int Redirect = 302;

	public const int RedirectMethod = 303;

	public const int SeeOther = 303;

	public const int NotModified = 304;

	public const int UseProxy = 305;

	public const int Unused = 306;

	public const int RedirectKeepVerb = 307;

	public const int TemporaryRedirect = 307;

	public const int BadRequest = 400;

	public const int Unauthorized = 401;

	public const int PaymentRequired = 402;

	public const int Forbidden = 403;

	public const int NotFound = 404;

	public const int MethodNotAllowed = 405;

	public const int NotAcceptable = 406;

	public const int ProxyAuthenticationRequired = 407;

	public const int RequestTimeout = 408;

	public const int Conflict = 409;

	public const int Gone = 410;

	public const int LengthRequired = 411;

	public const int PreconditionFailed = 412;

	public const int RequestEntityTooLarge = 413;

	public const int RequestUriTooLong = 414;

	public const int UnsupportedMediaType = 415;

	public const int RequestedRangeNotSatisfiable = 416;

	public const int ExpectationFailed = 417;

	public const int UpgradeRequired = 426;

	public const int InternalServerError = 500;

	public const int NotImplemented = 501;

	public const int BadGateway = 502;

	public const int ServiceUnavailable = 503;

	public const int GatewayTimeout = 504;

	public const int HttpVersionNotSupported = 505;

	public static bool IsTrustFailure(int webStatusCode)
	{
		switch (webStatusCode)
		{
		case 1:
		case 2:
		case 3:
		case 4:
		case 5:
			return true;
		default:
			return false;
		}
	}
}
