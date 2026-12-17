using System;

namespace CCC.Touch.DomainObjects;

public interface IMessagePrioritizationToken : IDisposable
{
	Guid Id { get; }

	bool WaitOne();

	bool Set();
}
