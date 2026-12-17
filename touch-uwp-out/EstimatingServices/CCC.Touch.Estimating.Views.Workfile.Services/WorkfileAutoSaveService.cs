using System;
using System.Reactive.Disposables;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Workfile.AutoSave;
using CCC.Touch.Estimating.Services;
using CCC.Touch.Estimating.Services.Messages;
using CCC.Touch.Estimating.Services.Workfile.AutoSave;
using CCC.Touch.Framework.Diagnostics.Tracing;
using CCC.Touch.Framework.Patterns.IoC;
using CCC.Touch.Framework.Patterns.Messaging;
using CCC.Touch.Framework.Threading;
using CCC.Touch.Framework.Windows.Diagnostics;
using CCC.Touch.Framework.Windows.Threading;

namespace CCC.Touch.Estimating.Views.Workfile.Services;

public sealed class WorkfileAutoSaveService : WorkfileServiceBase, IWorkfileAutoSaveService
{
	private readonly AsyncLock _asyncLock = new AsyncLock();

	private TaskCompletionSource<bool> _autoSaveTcs;

	private bool _isEnabled;

	private bool _isFeatureEnabled;

	private Timer _timer;

	public bool IsEnabled
	{
		get
		{
			return _isEnabled;
		}
		set
		{
			if (_isFeatureEnabled && _isEnabled != value && _timer != null)
			{
				_isEnabled = value;
				if (_isEnabled)
				{
					_timer.Start();
				}
				else
				{
					_timer.Stop();
				}
			}
		}
	}

	public event EventHandler AutoSaveStarting;

	public event EventHandler AutoSaveComplete;

	public WorkfileAutoSaveService(IContainer container)
		: base(container)
	{
		_timer = new Timer(onTickAsync, TimeSpan.FromSeconds(90.0), "AutoSaveTimer");
		IMessengerHub messengerHub = container.Resolve<IMessengerHub>();
		IFeatureRegulatorService featureRegulatorService = container.Resolve<IFeatureRegulatorService>();
		Task.Run(async () =>
		{
			WorkfileAutoSaveService workfileAutoSaveService = this;
			_ = workfileAutoSaveService._isFeatureEnabled;
			workfileAutoSaveService._isFeatureEnabled = await featureRegulatorService.IsAvailableAsync(ClientFeatureDeploymentConstants.PermanentlyApprovedEnableAutoSaveFeature);
		}).Wait();
		messengerHub.SubscribeStrong<ApplicationSuspendingMessage>(onSuspendingAsync).RegisterWith(this);
	}

	public Task<IDisposable> SuspendAsync()
	{
		return Task.Run(async () =>
		{
			using (await _asyncLock.LockAsync("SuspendAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\Workfile\\WorkfileAutoSaveService.cs", 77))
			{
				IsEnabled = false;
			}
			return Disposable.Create(() =>
			{
				IsEnabled = true;
			});
		});
	}

	public async Task TrySaveAsync()
	{
		await saveInternalAsync(forceSave: false);
	}

	public async Task ForceSaveAsync()
	{
		await saveInternalAsync(forceSave: true);
	}

	public Task saveInternalAsync(bool forceSave)
	{
		return Task.Run(async () =>
		{
			using (await _asyncLock.LockAsync("saveInternalAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\Workfile\\WorkfileAutoSaveService.cs", 100))
			{
				if (!_isEnabled && !forceSave)
				{
					return;
				}
				try
				{
					BreadcrumbTrail.Instance.Advance("Autosave Started");
					IDependencyChainService dependencyChainService = Container.Resolve<IDependencyChainService>();
					IIdentityService identityService = Container.Resolve<IIdentityService>();
					onAutoSaveStarting();
					using AutoSaveWorkfileChainState chainState = new AutoSaveWorkfileChainState(Container);
					await dependencyChainService.ExecuteAsync<IAutoSaveWorkfileChain, AutoSaveWorkfileChainState>(chainState);
					if (chainState.Exception != null)
					{
						Tracer.Error(chainState.Exception);
						return;
					}
					_autoSaveTcs = new TaskCompletionSource<bool>();
					await new AutoSaveStorageProxy(identityService.UserId).UpsertAsync(chainState.MetaDocument, chainState.Document);
				}
				catch (Exception ex)
				{
					Tracer.Error(ex);
				}
				finally
				{
					BreadcrumbTrail.Instance.Advance("Autosave Complete");
					_autoSaveTcs?.TrySetResult(result: true);
					onAutoSaveComplete();
				}
			}
		});
	}

	public Task ReleaseAsync()
	{
		if (!_isFeatureEnabled)
		{
			return TaskResult.Complete;
		}
		if (_timer != null)
		{
			_timer.Stop();
		}
		return Task.Run(async () =>
		{
			_ = 1;
			try
			{
				IIdentityService identityService = Container.Resolve<IIdentityService>();
				int userId = identityService.UserId;
				using (await _asyncLock.LockAsync("ReleaseAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\Workfile\\WorkfileAutoSaveService.cs", 173))
				{
					await new AutoSaveStorageProxy(userId).DeleteAsync();
				}
			}
			catch (Exception ex)
			{
				Tracer.Error(ex);
			}
		});
	}

	protected override void Dispose(bool disposing)
	{
		base.Dispose(disposing);
		if (_timer != null)
		{
			_timer.Stop();
			_timer.Dispose();
			_timer = null;
		}
	}

	private Task onSuspendingAsync(ApplicationSuspendingMessage arg)
	{
		arg.AddTask((_autoSaveTcs == null) ? TaskResult.Complete : _autoSaveTcs.Task);
		return TaskResult.Complete;
	}

	private Task onTickAsync()
	{
		return TrySaveAsync();
	}

	private void onAutoSaveComplete()
	{
		AutoSaveComplete?.Invoke(this, EventArgs.Empty);
	}

	private void onAutoSaveStarting()
	{
		AutoSaveStarting?.Invoke(this, EventArgs.Empty);
	}
}
