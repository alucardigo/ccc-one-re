using System.Collections.Generic;

namespace CCC.Touch.Estimating.Services;

public static class GlobalSettingNames
{
	public static readonly HashSet<string> GlobalSettings;

	public const string EstimateSequence = "EstimateSequence";

	public const string LastLoginDisplayName = "LastLoginDisplayName";

	public const string LastLoginUserName = "LastLoginUserName";

	public const string LastLoginPinCodeHash = "LastLoginPinCodeHash";

	public const string ProxyServerSettings = "ProxyServerSettings";

	public const string CurrentEnvironment = "CurrentEnvironment";

	public const string HasGoogleAnalyticsEnabled = "HasGoogleAnalyticsEnabled";

	public const string IsMultiUserEnabled = "IsMultiUserEnabled";

	public const string KnownLoginUsers = "KnownLoginUsers";

	public const string GoogleAnalyticsClientID = "GoogleAnalyticsClientID";

	static GlobalSettingNames()
	{
		GlobalSettings = new HashSet<string>();
		GlobalSettings.Add("EstimateSequence");
		GlobalSettings.Add("LastLoginDisplayName");
		GlobalSettings.Add("LastLoginUserName");
		GlobalSettings.Add("LastLoginPinCodeHash");
		GlobalSettings.Add("ProxyServerSettings");
		GlobalSettings.Add("CurrentEnvironment");
		GlobalSettings.Add("HasGoogleAnalyticsEnabled");
		GlobalSettings.Add("IsMultiUserEnabled");
		GlobalSettings.Add("KnownLoginUsers");
		GlobalSettings.Add("GoogleAnalyticsClientID");
	}
}
