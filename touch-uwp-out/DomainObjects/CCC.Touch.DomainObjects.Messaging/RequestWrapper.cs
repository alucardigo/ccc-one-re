namespace CCC.Touch.DomainObjects.Messaging;

public sealed class RequestWrapper<T>
{
	public short ClientVersion { get; set; }

	public RequestAuthorizationData AuthorizationData { get; set; }

	public T Data { get; set; }

	public RequestWrapper()
	{
		ClientVersion = 63;
	}
}
