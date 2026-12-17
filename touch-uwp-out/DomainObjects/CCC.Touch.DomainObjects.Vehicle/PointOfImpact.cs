using System.ComponentModel.DataAnnotations;
using CCC.Touch.DomainObjects.Vehicles.Attributes;

namespace CCC.Touch.DomainObjects.Vehicle;

public enum PointOfImpact
{
	[Display(Name = "")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("")]
	POI0 = 1,
	[Display(Name = "Right Front")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("01 Right Front")]
	POI1 = 2,
	[Display(Name = "Right Pillar")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("02 Right Front Pillar (Right Side)")]
	POI2 = 3,
	[Display(Name = "Right Side")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("03 Right T-Bone (Right Side)")]
	POI3 = 4,
	[Display(Name = "Right Quarter Panel")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("04 Right Qtr Post (Right Side)")]
	POI4 = 5,
	[Display(Name = "Right Rear")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("05 Right Rear")]
	POI5 = 6,
	[Display(Name = "Rear")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("06 Rear")]
	POI6 = 7,
	[Display(Name = "Left Rear")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("07 Left Rear")]
	POI7 = 8,
	[Display(Name = "Left Quarter Panel")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("08 Left Qtr Post (Left Side)")]
	POI8 = 9,
	[Display(Name = "Left Side")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("09 Left T-Bone (Left Side)")]
	POI9 = 10,
	[Display(Name = "Left Pillar")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("10 Left Front Pillar (Left Side)")]
	POI10 = 11,
	[Display(Name = "Left Front")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("11 Left Front")]
	POI11 = 12,
	[Display(Name = "Front")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("12 Front")]
	POI12 = 13,
	[Display(Name = "Rollover")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("13 Rollover")]
	POI13 = 14,
	[Display(Name = "Unknown")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("14 Unknown")]
	POI14 = 15,
	[Display(Name = "Total Loss")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("15 Total Loss")]
	POI15 = 16,
	[Display(Name = "Non-Collision")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("16 Non-Collision")]
	POI16 = 17,
	[Display(Name = "Left & Right Side")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("17 Left & Right Side")]
	POI17 = 18,
	[Display(Name = "Front & Rear")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("18 Front & Rear")]
	POI18 = 19,
	[Display(Name = "All Over")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("19 All Over")]
	POI19 = 20,
	[Display(Name = "Strip")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("20 Strip")]
	POI20 = 21,
	[Display(Name = "Undercarriage")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("21 Undercarriage")]
	POI21 = 22,
	[Display(Name = "Total Burn")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("22 Total Burn")]
	POI22 = 23,
	[Display(Name = "Interior Burn")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("23 Interior Burn")]
	POI23 = 24,
	[Display(Name = "Engine Burn")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("24 Engine Burn")]
	POI24 = 25,
	[Display(Name = "Fresh Water")]
	[PointOfImpactDescription("25 Fresh Water")]
	[VehiclePointOfImpact]
	POI25 = 26,
	[Display(Name = "Salt Water")]
	[PointOfImpactDescription("26 Salt Water")]
	[VehiclePointOfImpact]
	POI26 = 27,
	[Display(Name = "Hail")]
	[PointOfImpactDescription("27 Hail")]
	[VehiclePointOfImpact]
	POI27 = 28,
	[Display(Name = "Glass")]
	[PointOfImpactDescription("28 Glass")]
	[VehiclePointOfImpact]
	POI28 = 29,
	[Display(Name = "Vandalism")]
	[VehiclePointOfImpact]
	[PointOfImpactDescription("29 Vandalism")]
	POI29 = 30,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("30 Fire-Total Loss")]
	POI30 = 31,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("31 Flood")]
	POI31 = 32,
	[VehiclePointOfImpact]
	POI32 = 33,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("33 No Damage")]
	POI33 = 34,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("34 All OVer")]
	POI34 = 35,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("35 Engine")]
	POI35 = 36,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("36 Windshield")]
	POI36 = 37,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("37 Left Windshield")]
	POI37 = 38,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("38 Right Windshield")]
	POI38 = 39,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("39 Back Glass")]
	POI39 = 40,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("40 Left Front Door Glass")]
	POI40 = 41,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("41 Right Front Door Glass")]
	POI41 = 42,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("42 Left Front Vent Glass")]
	POI42 = 43,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("43 Right Front Vent Glass")]
	POI43 = 44,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("44 Left Rear Door Glass")]
	POI44 = 45,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("45 Right Rear Door Glass")]
	POI45 = 46,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("46 Left Rear Vent Glass")]
	POI46 = 47,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("47 Right Rear Vent Glass")]
	POI47 = 48,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("48 Left Rear Quarter Glass")]
	POI48 = 49,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("49 Right Rear Quarter Glass")]
	POI49 = 50,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("50 Left Side Middle Glass")]
	POI50 = 51,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("51 Right Side Middle Glass")]
	POI51 = 52,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("52 Left Headlamp")]
	POI52 = 53,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("53 Right Headlamp")]
	POI53 = 54,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("54 Left Tailamp")]
	POI54 = 55,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("55 Right Tailamp")]
	POI55 = 56,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("56 Sunroof")]
	POI56 = 57,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("57 Left T-Top")]
	POI57 = 58,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("58 Right T-Top")]
	POI58 = 59,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("59 Slider")]
	POI59 = 60,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("60 Left Back Glass")]
	POI60 = 61,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("61 Right Back Glass")]
	POI61 = 62,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("62 Left Mirror")]
	POI62 = 63,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("64 Right Mirror")]
	POI63 = 64,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("64 Other")]
	POI64 = 65,
	[VehiclePointOfImpact]
	[PointOfImpactDescription("65 All Glass")]
	POI65 = 66,
	[VehiclePointOfImpact]
	POIHail = 100,
	[VehiclePointOfImpact]
	POIGlass = 101,
	[Display(Name = "01 Right Front")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("01 Right Front")]
	MCPOI1 = 1001,
	[Display(Name = "02 Right Side")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("02 Right Side")]
	MCPOI2 = 1002,
	[Display(Name = "03 Right Rear")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("03 Right Rear")]
	MCPOI3 = 1003,
	[Display(Name = "04 Rear")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("04 Rear")]
	MCPOI4 = 1004,
	[Display(Name = "05 Left Rear")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("05 Left Rear")]
	MCPOI5 = 1005,
	[Display(Name = "06 Left Side")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("06 Left Side")]
	MCPOI6 = 1006,
	[Display(Name = "07 Left Front")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("07 Left Front")]
	MCPOI7 = 1007,
	[Display(Name = "08 Front")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("08 Front")]
	MCPOI8 = 1008,
	[Display(Name = "09 Unknown")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("09 Unknown")]
	MCPOI9 = 1009,
	[Display(Name = "10 Total Loss")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("10 Total Loss")]
	MCPOI10 = 1010,
	[Display(Name = "11 Non-Collision")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("11 Non Collision")]
	MCPOI11 = 1011,
	[Display(Name = "12 Left & Right Side")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("12 Left & Right Side")]
	MCPOI12 = 1012,
	[Display(Name = "13 Front & Rear")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("13 Front & Rear")]
	MCPOI13 = 1013,
	[Display(Name = "14 All Over")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("14 All Over")]
	MCPOI14 = 1014,
	[Display(Name = "15 Strip")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("15 Strip")]
	MCPOI15 = 1015,
	[Display(Name = "16 Total Burn")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("16 Total Burn")]
	MCPOI16 = 1016,
	[Display(Name = "17 Engine Burn")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("17 Engine Burn")]
	MCPOI17 = 1017,
	[Display(Name = "18 Fresh Water")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("18 Fresh Water")]
	MCPOI18 = 1018,
	[Display(Name = "19 Salt Water")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("19 Salt Water")]
	MCPOI19 = 1019,
	[Display(Name = "20 Glass")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("20 Glass")]
	MCPOI20 = 1020,
	[Display(Name = "21 Vandalized")]
	[MotorcyclePointOfImpact]
	[PointOfImpactDescription("21 Vandalized")]
	MCPOIGlass = 1021
}
