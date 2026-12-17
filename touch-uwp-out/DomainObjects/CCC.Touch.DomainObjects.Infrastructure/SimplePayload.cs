using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Infrastructure;

public sealed class SimplePayload
{
	public string RootElementName { get; private set; }

	public string RootElementNamespace { get; private set; }

	public string PayloadData { get; private set; }

	public SimplePayload(string rootElementName, string rootElementNamespace, string payloadData)
	{
		Guard.RequireIsNotNull(rootElementName, "rootElementName");
		RootElementName = rootElementName;
		Guard.RequireIsNotNull(rootElementNamespace, "rootElementNamespace");
		RootElementNamespace = rootElementNamespace;
		Guard.RequireIsNotNull(payloadData, "payloadData");
		PayloadData = payloadData;
	}
}
