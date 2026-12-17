using System.Text.RegularExpressions;
using CCC.Touch.DomainObjects.Vehicle;
using CCC.Touch.Framework.Utility;

namespace CCC.APD.Estimating.DomainObjects;

public static class StandardVehicleExtensions
{
	private static class DodgeRepairMethodConstraints
	{
		public const string DodgeMakeCode = "DODG";

		public const string SubstituteMakeCode = "RAM";

		public static string GetMakeCode(short year, string modelNumber, string vehicleType, string motorChapterID)
		{
			if (new Regex("^D(R|E|O)3TB14$").IsMatch(motorChapterID) && year == 2014 && vehicleType.ToUpper().Equals(VehicleType.Van))
			{
				return "RAM";
			}
			if (new Regex("^D(R|E|O)3TH10$").IsMatch(motorChapterID) && (year == 2011 || year == 2012) && vehicleType.ToUpper().Equals("P"))
			{
				return "RAM";
			}
			if (new Regex("^D(R|E|O)3TH13$").IsMatch(motorChapterID) && (year == 2013 || year == 2014) && vehicleType.ToUpper().Equals("P"))
			{
				return "RAM";
			}
			if (new Regex("^D(R|E|O)3TM13$").IsMatch(motorChapterID) && (year == 2013 || year == 2014) && vehicleType.ToUpper().Equals("P"))
			{
				return "RAM";
			}
			if (new Regex("^D(R|E|O)3TM09$").IsMatch(motorChapterID) && (year == 2011 || year == 2012) && vehicleType.ToUpper().Equals("P"))
			{
				return "RAM";
			}
			if (new Regex("^D(R|E|O)3TF08$").IsMatch(motorChapterID) && year == 2011 && vehicleType.ToUpper().Equals("P"))
			{
				return "RAM";
			}
			if (new Regex("^D(R|E|O)3TE08$").IsMatch(motorChapterID) && (year == 2013 || year == 2014) && modelNumber.ToUpper().Equals("155M"))
			{
				return "RAM";
			}
			if (new Regex("^D(R|E|O)3TE08$").IsMatch(motorChapterID) && year == 2012 && modelNumber.ToUpper().Equals("155J"))
			{
				return "RAM";
			}
			return "DODG";
		}
	}

	public const int AvidIdThreshold = 400000;

	public static bool IsLegacyId(this StandardVehicle standardVehicle, string standardVehicleId)
	{
		bool result = false;
		if (standardVehicleId == null)
		{
			return result;
		}
		if (ValueEncoder.Base36.DecodeToInt32(standardVehicleId) <= 400000)
		{
			result = true;
		}
		return result;
	}

	public static bool IsLegacy(this StandardVehicle standardVehicle)
	{
		bool flag = false;
		return standardVehicle?.IsLegacyId(standardVehicle.StandardVehicleId) ?? flag;
	}

	public static string GetRepairMethodsMakeCode(this StandardVehicle standardVehicle)
	{
		string makeCode = standardVehicle.MakeCode;
		string result = makeCode;
		if (makeCode == "DODG")
		{
			result = DodgeRepairMethodConstraints.GetMakeCode(standardVehicle.Year, standardVehicle.ModelNumber ?? string.Empty, standardVehicle.TypeCode ?? string.Empty, standardVehicle.MotorChapterId ?? string.Empty);
		}
		return result;
	}
}
