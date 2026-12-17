using System.Collections.Generic;

namespace CCC.Touch.DomainObjects;

public static class ClientUrlUtility
{
	private const int DefaultTimeoutSeconds = 30;

	private const int DefaultDownloadBlockSize = 1000;

	private const string TimeoutParameterName = "timeoutSeconds";

	private const string AuthorizationKeyName = "authorizationKey";

	private const string DownloadBlockSizeName = "downloadBlockSize";

	public static int GetDownloadBlockSize(ClientUrl clientUrl)
	{
		int result = 1000;
		Dictionary<string, string> parameters = clientUrl.GetParameters();
		if (parameters != null && parameters.TryGetValue("downloadBlockSize", out var value))
		{
			result = int.Parse(value);
		}
		return result;
	}

	public static int GetTimeoutSeconds(ClientUrl clientUrl)
	{
		int result = 30;
		Dictionary<string, string> parameters = clientUrl.GetParameters();
		if (parameters != null && parameters.TryGetValue("timeoutSeconds", out var value))
		{
			result = int.Parse(value);
		}
		return result;
	}

	public static string GetAuthorizationKey(ClientUrl clientUrl)
	{
		Dictionary<string, string> parameters = clientUrl.GetParameters();
		if (parameters != null && parameters.TryGetValue("authorizationKey", out var value))
		{
			return value;
		}
		return null;
	}
}
