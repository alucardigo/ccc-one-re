using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Infrastructure;

public sealed class ApplicationInformation
{
	private string _applicationName;

	public string ApplicationName
	{
		get
		{
			if (string.IsNullOrEmpty(_applicationName))
			{
				return "CCCONE";
			}
			return _applicationName;
		}
		set
		{
			_applicationName = value;
		}
	}

	public string ApplicationVersion { get; private set; }

	public ApplicationInformation(string applicationName, string applicationVersion)
	{
		Guard.AssertIsValidString(applicationName, "applicationName");
		Guard.AssertIsValidString(applicationVersion, "applicationVersion");
		ApplicationName = applicationName;
		ApplicationVersion = applicationVersion;
	}

	public ApplicationInformation(string applicationVersion)
	{
		Guard.AssertIsValidString(applicationVersion, "applicationVersion");
		ApplicationVersion = applicationVersion;
	}
}
