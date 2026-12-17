using System;
using System.Threading.Tasks;

namespace CCC.Touch.Framework.ComponentModel;

public interface IRefresh
{
	event EventHandler<EventArgs> RefreshStarted;

	Task RefreshAsync(bool forceRefresh = false);
}
