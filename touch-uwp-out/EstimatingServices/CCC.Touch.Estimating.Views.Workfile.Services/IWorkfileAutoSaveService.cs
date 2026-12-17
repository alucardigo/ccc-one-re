using System;
using System.Threading.Tasks;

namespace CCC.Touch.Estimating.Views.Workfile.Services;

public interface IWorkfileAutoSaveService
{
	bool IsEnabled { get; set; }

	event EventHandler AutoSaveStarting;

	event EventHandler AutoSaveComplete;

	Task ReleaseAsync();

	Task<IDisposable> SuspendAsync();

	Task ForceSaveAsync();

	Task TrySaveAsync();
}
