using System.Text;
using CCC.APD.Estimating.DomainObjects;

namespace CCC.Touch.DomainObjects.Vehicle;

public static class VehicleDataUtility
{
	public static string GetDescription(int? vehicleYear, string vehicleMake, string vehicleModel, string vehicleBodyStyle = null, string vehicleEngine = null)
	{
		StringBuilder stringBuilder = new StringBuilder();
		if (vehicleYear.HasValue)
		{
			stringBuilder.AppendFormat("{0:##00}", new object[1] { vehicleYear.Value });
		}
		if (!string.IsNullOrWhiteSpace(vehicleMake))
		{
			stringBuilder.AppendFormat(" {0}", new object[1] { vehicleMake.SafeTrim() });
		}
		if (!string.IsNullOrWhiteSpace(vehicleModel))
		{
			stringBuilder.AppendFormat(" {0}", new object[1] { vehicleModel.SafeTrim() });
		}
		if (!string.IsNullOrWhiteSpace(vehicleBodyStyle))
		{
			stringBuilder.AppendFormat(" {0}", new object[1] { vehicleBodyStyle.SafeTrim() });
		}
		if (!string.IsNullOrWhiteSpace(vehicleEngine))
		{
			stringBuilder.AppendFormat(" {0}", new object[1] { vehicleEngine.SafeTrim() });
		}
		return stringBuilder.ToString();
	}

	public static string GetDescription(VehicleDescription description)
	{
		return GetDescription(description.Year, description.Make, description.Model, description.BodyStyle, description.Engine);
	}

	public static MotorChapterOrigin GetChapterOrigin(VehicleDescription description)
	{
		if (!string.IsNullOrWhiteSpace(description.MotorChapterID))
		{
			switch (description.MotorChapterID[0])
			{
			case 'D':
				return MotorChapterOrigin.Domestic;
			case 'A':
			case 'E':
			case 'I':
				return MotorChapterOrigin.Import;
			case '#':
				return MotorChapterOrigin.Generic;
			default:
				return MotorChapterOrigin.None;
			}
		}
		return MotorChapterOrigin.None;
	}

	public static string SafeGetDescription(this VehicleData vehicle)
	{
		if (vehicle != null)
		{
			return vehicle.GetDescription();
		}
		return string.Empty;
	}

	public static VehicleDescription ConvertToVehicleDescription(StandardVehicle standardVehicle)
	{
		return new VehicleDescription
		{
			BodyStyle = standardVehicle.BodyStyleName,
			BodyStyleCode = standardVehicle.BodyStyleCode,
			EngineCode = standardVehicle.EngineCode,
			Engine = standardVehicle.EngineName,
			Make = standardVehicle.MakeCode,
			Model = standardVehicle.ModelName,
			ModelCode = standardVehicle.ModelCode,
			ModelNumber = standardVehicle.ModelNumber,
			StandardVehicleID = standardVehicle.StandardVehicleId,
			VehicleType = standardVehicle.TypeCode,
			Year = standardVehicle.Year
		};
	}

	public static VehicleDescription ConvertToVehicleDescription(MotorChapterVehicleSearchResult genericMotorChapter, VehicleData vehicleData)
	{
		VehicleDescription vehicleDescription = new VehicleDescription();
		if (genericMotorChapter != null)
		{
			vehicleDescription.BodyStyle = genericMotorChapter.BodyStyleName;
			vehicleDescription.BodyStyleCode = genericMotorChapter.BodyStyleCode;
			vehicleDescription.EngineCode = genericMotorChapter.EngineCode;
			vehicleDescription.Engine = genericMotorChapter.EngineName;
			vehicleDescription.Make = genericMotorChapter.MakeCode ?? genericMotorChapter.MakeName;
			vehicleDescription.Model = genericMotorChapter.ModelName;
			vehicleDescription.ModelCode = genericMotorChapter.ModelCode;
		}
		if (vehicleData != null)
		{
			vehicleDescription.VehicleType = vehicleData.VehicleType;
			vehicleDescription.Year = vehicleData.Year;
		}
		return vehicleDescription;
	}
}
