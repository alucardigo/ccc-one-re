using System;
using System.Threading.Tasks;

namespace CCC.Touch.Framework.ComponentModel;

public interface IActivate
{
	bool IsActivated { get; }

	event EventHandler<ActivationEventArgs> Activated;

	Task ActivateAsync();
}
