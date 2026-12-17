using System;

namespace CCC.Touch.Framework.Diagnostics;

public class MemoryLeakAsserter
{
	private readonly WeakReference _reference;

	public MemoryLeakAsserter(object obj)
	{
		_reference = new WeakReference(obj);
	}

	public void AssertIsDead()
	{
		GC.Collect();
		GC.WaitForPendingFinalizers();
		GC.Collect();
		Guard.Require<CCCException>(!_reference.IsAlive, "Object is still alive.");
	}
}
