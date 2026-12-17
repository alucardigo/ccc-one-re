using System;

namespace CCC.Touch.DomainObjects.Vehicles;

public class Refurb
{
	public string Code { get; set; }

	public string Category { get; set; }

	public decimal? PurchasePrice { get; set; }

	public DateTime? PurchaseDate { get; set; }

	public bool? DateSet { get; set; }

	public int? Mileage { get; set; }

	public string Fuel { get; set; }

	public string PaintType { get; set; }

	public int? NumTires { get; set; }

	public string TireWear { get; set; }

	public string InteriorType { get; set; }

	public string AfOption { get; set; }

	public decimal? RestorePrice { get; set; }
}
