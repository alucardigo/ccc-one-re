using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Estimating;

public enum MaterialType
{
	[Display(Name = "Paint")]
	MAPA = 1,
	[Display(Name = "Shop")]
	MASH,
	[Display(Name = "Hazardous Waste")]
	MAHW,
	[Display(Name = "2-Stage Paint (Clear Coat)")]
	MA2S,
	[Display(Name = "3-Stage Paint")]
	MA3S,
	[Display(Name = "2-Tone Paint")]
	MA2T,
	[Display(Name = "Blend")]
	MABL,
	[Display(Name = "Color Sand and Buff")]
	MACS,
	[Display(Name = "Tire Disposal")]
	MATD,
	[Display(Name = "Material Total")]
	MAT
}
