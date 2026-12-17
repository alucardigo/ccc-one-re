using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class LoginRequest
{
	private string _applicationVersion;

	private string _machineName;

	private string _machineIp;

	private string _deviceManufacturer;

	private string _deviceModel;

	private string _clientOsVersion;

	public string Username { get; set; }

	public string Password { get; set; }

	public bool IsNonCached { get; set; }

	public string ApplicationVersion
	{
		get
		{
			return _applicationVersion;
		}
		set
		{
			Guard.AssertIsValidString("ApplicationVersion", value, 1, 20);
			_applicationVersion = value;
		}
	}

	public string MachineName
	{
		get
		{
			return _machineName;
		}
		set
		{
			Guard.RequireIsNotNull("MachineName", value);
			_machineName = value.SafeTruncate(100);
		}
	}

	public string MachineIp
	{
		get
		{
			return _machineIp;
		}
		set
		{
			_machineIp = value.SafeTruncate(50);
		}
	}

	public string DeviceManufacturer
	{
		get
		{
			return _deviceManufacturer;
		}
		set
		{
			_deviceManufacturer = value.SafeTruncate(50);
		}
	}

	public string DeviceModel
	{
		get
		{
			return _deviceModel;
		}
		set
		{
			_deviceModel = value.SafeTruncate(50);
		}
	}

	public string ClientOsVersion
	{
		get
		{
			return _clientOsVersion;
		}
		set
		{
			_clientOsVersion = value.SafeTruncate(50);
		}
	}
}
