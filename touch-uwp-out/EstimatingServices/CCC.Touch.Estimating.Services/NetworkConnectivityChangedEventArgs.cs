using System;

namespace CCC.Touch.Estimating.Services;

public class NetworkConnectivityChangedEventArgs : EventArgs
{
	public bool IsNetworkConnected { get; set; }

	public NetworkConnectivityChangedEventArgs(bool isNetworkConnected)
	{
		IsNetworkConnected = isNetworkConnected;
	}
}
