using System;

namespace CCC.Touch.Framework;

public interface ICompositeDisposable : IDisposable
{
	void AddSubscription(IDisposable disposable);

	void RemoveSubscription(IDisposable disposable);

	bool ContainsSubscription(IDisposable disposable);
}
