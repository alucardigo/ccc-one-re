using System;

namespace CCC.Touch.DomainObjects;

public sealed class MessagePriorityAttribute : Attribute
{
	public MessagePriority MessagePriority { get; set; }

	public MessagePriorityAttribute()
	{
		MessagePriority = MessagePriority.Normal;
	}
}
