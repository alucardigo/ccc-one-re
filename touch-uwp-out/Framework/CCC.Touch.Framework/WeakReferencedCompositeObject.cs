using System;

namespace CCC.Touch.Framework;

public class WeakReferencedCompositeObject : CompositeObject
{
	private WeakReference _reference;

	public WeakReference Reference
	{
		get
		{
			return _reference;
		}
		private set
		{
			_reference = value;
		}
	}

	public WeakReferencedCompositeObject(object obj)
	{
		Reference = new WeakReference(obj);
	}
}
