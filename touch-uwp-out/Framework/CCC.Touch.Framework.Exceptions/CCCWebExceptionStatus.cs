namespace CCC.Touch.Framework.Exceptions;

public enum CCCWebExceptionStatus
{
	Success,
	NameResolutionFailure,
	ConnectFailure,
	ReceiveFailure,
	SendFailure,
	PipelineFailure,
	RequestCanceled,
	ProtocolError,
	ConnectionClosed,
	TrustFailure,
	SecureChannelFailure,
	ServerProtocolViolation,
	KeepAliveFailure,
	Pending,
	Timeout,
	ProxyNameResolutionFailure,
	UnknownError,
	MessageLengthLimitExceeded,
	CacheEntryNotFound,
	RequestProhibitedByCachePolicy,
	RequestProhibitedByProxy
}
