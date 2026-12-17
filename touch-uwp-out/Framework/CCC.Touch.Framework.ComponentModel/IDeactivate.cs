using System;
using System.Threading.Tasks;

namespace CCC.Touch.Framework.ComponentModel;

public interface IDeactivate
{
	bool IsActivated { get; }

	event EventHandler<DeactivationEventArgs> AttemptingDeactivation;

	event EventHandler<DeactivationEventArgs> Deactivated;

	Task DeactivateAsync(bool close);
}
