namespace CCC.Touch.DomainObjects.Messaging;

public sealed class ResponseWrapper<T>
{
	public T Payload { get; set; }
}
