using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Attachments;

public enum AttachmentClassification : byte
{
	[Display(Name = "None")]
	None = 0,
	[Display(Name = "Right Front")]
	RightFront = 1,
	[Display(Name = "Right Pillar")]
	RightFender = 2,
	[Display(Name = "Right Side")]
	RightTbone = 3,
	[Display(Name = "Right Quarter Panel")]
	RightQuarterPanel = 4,
	[Display(Name = "Right Rear")]
	RightRear = 5,
	[Display(Name = "Left Front")]
	LeftFront = 6,
	[Display(Name = "Left Pillar")]
	LeftFender = 7,
	[Display(Name = "Left Side")]
	LeftTbone = 8,
	[Display(Name = "Left Quarter Panel")]
	LeftQuarterPanel = 9,
	[Display(Name = "Left Rear")]
	LeftRear = 10,
	[Display(Name = "Front")]
	Front = 11,
	[Display(Name = "Rear")]
	Rear = 12,
	[Display(Name = "VIN Number")]
	VinNumber = 13,
	[Display(Name = "Dash Plate")]
	DashPlate = 14,
	[Display(Name = "License Plate")]
	LicensePlate = 15,
	[Display(Name = "Name Plate")]
	NamePlate = 16,
	[Display(Name = "Odometer")]
	Odometer = 17,
	[Display(Name = "Oil Change Sticker")]
	OilChangeSticker = 18,
	[Display(Name = "Headrests")]
	Headrests = 19,
	[Display(Name = "Exterior")]
	Exterior = 20,
	[Display(Name = "Interior")]
	Interior = 21,
	[Display(Name = "Walk Around")]
	WalkAround = 22,
	[Display(Name = "Rollover")]
	Rollover = 25,
	[Display(Name = "Fuel")]
	Fuel = 26,
	[Display(Name = "Damage Left")]
	DamageLeft = 27,
	[Display(Name = "Damage Right")]
	DamageRight = 28,
	[Display(Name = "Damage Center")]
	DamageCenter = 29
}
