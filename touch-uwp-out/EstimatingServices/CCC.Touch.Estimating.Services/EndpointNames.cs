using System.Collections.Generic;

namespace CCC.Touch.Estimating.Services;

public static class EndpointNames
{
	public const string Touch = "Touch";

	public const string DataBundle = "DataBundle";

	public const string InternalUserPassword = "InternalUserPassword";

	public const string VIS = "VIS";

	public const string VehicleOptionsReport = "Vehicle Options Report";

	public const string Profiles = "Profiles";

	public const string ProxyServerTest = "ProxyServerTest";

	public const string Advisor = "Advisor";

	public const string Logon = "Logon";

	public const string RpsData = "RpsData";

	public const string Events = "Events";

	public const string StatusChange = "StatusChange";

	public const string OecParts = "OecParts";

	public static readonly HashSet<string> Endpoints;

	static EndpointNames()
	{
		Endpoints = new HashSet<string>();
		Endpoints.Add("Touch");
		Endpoints.Add("DataBundle");
		Endpoints.Add("InternalUserPassword");
		Endpoints.Add("VIS");
		Endpoints.Add("Profiles");
		Endpoints.Add("Vehicle Options Report");
		Endpoints.Add("ProxyServerTest");
		Endpoints.Add("Advisor");
		Endpoints.Add("Logon");
		Endpoints.Add("RpsData");
		Endpoints.Add("Events");
		Endpoints.Add("StatusChange");
		Endpoints.Add("OecParts");
	}
}
