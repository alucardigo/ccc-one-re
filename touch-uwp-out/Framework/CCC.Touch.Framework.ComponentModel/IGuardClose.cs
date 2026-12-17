using System;

namespace CCC.Touch.Framework.ComponentModel;

public interface IGuardClose : IClose
{
	void CanClose(Action<bool> callback);
}
