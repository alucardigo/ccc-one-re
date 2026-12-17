using System;

namespace CCC.Touch.Estimating.Services;

public interface INetworkConnectivityService
{
	bool IsNetworkConnected { get; }

	event EventHandler<NetworkConnectivityChangedEventArgs> NetworkConnectivityChanged;

	void EnsureNetworkConnected();
}
