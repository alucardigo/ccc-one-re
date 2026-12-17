using System.Text;
using CCC.Touch.DomainObjects.Vehicle;

namespace CCC.Touch.DomainObjects.Vehicles;

public static class VehicleUtility
{
	public static string GetDescription(VehicleData vehicle)
	{
		if (vehicle != null)
		{
			return GetDescription(vehicle.Year, vehicle.MakeCode, vehicle.ModelName);
		}
		return string.Empty;
	}

	public static string GetDescription(int? vehicleYear, string vehicleMake, string vehicleModel)
	{
		string text = null;
		if (vehicleYear.HasValue)
		{
			text = vehicleYear.Value.ToString();
		}
		if (!string.IsNullOrEmpty(vehicleMake))
		{
			text = appendString(text, vehicleMake.Trim());
		}
		if (!string.IsNullOrEmpty(vehicleModel))
		{
			text = appendString(text, vehicleModel.Trim());
		}
		return text;
	}

	public static string GetDescription(int? vehicleYear, string vehicleMake, string vehicleModel, string vehicleBodyStyle, string vehicleEngine)
	{
		string text = null;
		if (vehicleYear.HasValue)
		{
			text = vehicleYear.Value.ToString();
		}
		if (!string.IsNullOrEmpty(vehicleMake))
		{
			text = appendString(text, vehicleMake.Trim());
		}
		if (!string.IsNullOrEmpty(vehicleModel))
		{
			text = appendString(text, vehicleModel);
		}
		if (!string.IsNullOrEmpty(vehicleBodyStyle))
		{
			text = appendString(text, vehicleBodyStyle);
		}
		if (!string.IsNullOrEmpty(vehicleEngine))
		{
			text = appendString(text, vehicleEngine);
		}
		return text;
	}

	public static string GetUniqueVinSubstring(string vin)
	{
		if (string.IsNullOrEmpty(vin))
		{
			return "NULL";
		}
		if (vin.Length != 17)
		{
			return "UNK";
		}
		StringBuilder stringBuilder = new StringBuilder(10);
		stringBuilder.Append(vin.Substring(0, 3));
		stringBuilder.Append(vin.Substring(10, 1));
		stringBuilder.Append(vin.Substring(11, 6));
		return stringBuilder.ToString();
	}

	private static string appendString(string originalString, string stringToAppend)
	{
		if (!string.IsNullOrEmpty(originalString))
		{
			return string.Format("{0} {1}", new object[2] { originalString, stringToAppend });
		}
		return stringToAppend;
	}
}
