using CCC.Touch.Framework;

namespace CCC.Touch.DomainObjects.Workfile;

public sealed class EstimateSourceVendorCode
{
	public const string CCC = "C";

	public const string Mitchell = "M";

	public const string ADP = "A";

	public const string Native = "N";

	public const string EmsAssignment = "S";

	public static bool IsNativeWorkfile(string estimateSourceVendorCode)
	{
		if (!string.IsNullOrEmpty(estimateSourceVendorCode))
		{
			return estimateSourceVendorCode == "N";
		}
		return true;
	}

	public static bool IsNativeEms(string estimateSourceVendorCode, string estimateSoftwareVersion)
	{
		if (estimateSourceVendorCode == "C" && !string.IsNullOrEmpty(estimateSoftwareVersion) && int.TryParse(estimateSoftwareVersion.SafeLeft(1), out var result))
		{
			return result >= 5;
		}
		return false;
	}

	public static string ToEmsVendorCode(string estimateSourceVendorCode)
	{
		switch (estimateSourceVendorCode)
		{
		case "C":
		case "N":
			return "C";
		case "M":
			return "M";
		case "A":
			return "A";
		default:
			throw new CCCEnumSwitchException(estimateSourceVendorCode);
		}
	}
}
