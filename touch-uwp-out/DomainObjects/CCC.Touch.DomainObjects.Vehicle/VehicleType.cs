using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Vehicle;

public sealed class VehicleType : LookupItem
{
	public static class ClassificationConst
	{
		public const int Vehicle = 1;

		public const int Motorcycle = 6;
	}

	public const string CarCode = "C";

	public const string PickupCode = "P";

	public const string SpecialtyCode = "S";

	public const string UtilityCode = "U";

	public const string VanCode = "V";

	public static readonly VehicleType Car;

	public static readonly VehicleType Pickup;

	public static readonly VehicleType SpecialtyVehicle;

	public static readonly VehicleType UtilityVehicle;

	public static readonly VehicleType Van;

	public static readonly Dictionary<string, VehicleType> VehicleTypes;

	public byte ClassificationID { get; set; }

	static VehicleType()
	{
		Car = new VehicleType("C", "Car");
		Pickup = new VehicleType("P", "Pickup");
		SpecialtyVehicle = new VehicleType("S", "Specialty Vehicle");
		UtilityVehicle = new VehicleType("U", "UTV");
		Van = new VehicleType("V", "Van");
		VehicleTypes = new Dictionary<string, VehicleType>();
		VehicleTypes.Add(Car.Code, Car);
		VehicleTypes.Add(Pickup.Code, Pickup);
		VehicleTypes.Add(SpecialtyVehicle.Code, SpecialtyVehicle);
		VehicleTypes.Add(UtilityVehicle.Code, UtilityVehicle);
		VehicleTypes.Add(Van.Code, Van);
	}

	private VehicleType(string code, string name)
	{
		Code = code;
		Name = name;
	}

	public VehicleType()
	{
	}
}
