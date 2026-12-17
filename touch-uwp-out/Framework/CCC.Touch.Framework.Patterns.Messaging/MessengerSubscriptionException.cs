using System;

namespace CCC.Touch.Framework.Patterns.Messaging;

public class MessengerSubscriptionException : Exception
{
	private const string ErrorText = "Unable to add subscription for {0} : {1}";

	public MessengerSubscriptionException(Type messageType, string reason)
		: base(string.Format("Unable to add subscription for {0} : {1}", new object[2] { messageType, reason }))
	{
	}

	public MessengerSubscriptionException(Type messageType, string reason, Exception innerException)
		: base(string.Format("Unable to add subscription for {0} : {1}", new object[2] { messageType, reason }), innerException)
	{
	}
}
