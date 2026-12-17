using System;
using System.ComponentModel.DataAnnotations;

namespace CCC.Core.DomainObjects;

[Flags]
public enum SopWarningLightType
{
	[Display(Name = "Check Engine")]
	Engine = 1,
	[Display(Name = "Warning")]
	Warning = 2,
	[Display(Name = "ABS")]
	ABS = 4,
	[Display(Name = "Brake")]
	Brake = 8,
	[Display(Name = "Battery")]
	Battery = 0x10,
	[Display(Name = "Tire Pressure")]
	TirePressure = 0x20,
	[Display(Name = "Oil Pressure")]
	OilPressure = 0x40,
	[Display(Name = "Airbag")]
	Airbag = 0x80,
	[Display(Name = "Traction Control")]
	Traction = 0x100,
	[Display(Name = "Glow Plug")]
	GlowPlug = 0x200,
	[Display(Name = "Temperature")]
	Temperature = 0x400,
	[Display(Name = "Other Warning")]
	Other = 0x40000000
}
