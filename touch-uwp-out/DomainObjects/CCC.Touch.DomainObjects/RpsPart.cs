using System;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects;

[DataContract(Name = "p")]
public sealed class RpsPart
{
	[DataMember(Name = "dh")]
	public decimal DamageHours { get; set; }

	[DataMember(Name = "d")]
	public string Description { get; set; }

	[DataMember(Name = "ic")]
	public string InterchangeCode { get; set; }

	[DataMember(Name = "id")]
	public string InterchangeDescription { get; set; }

	[DataMember(Name = "pc")]
	public short PartCode { get; set; }

	[DataMember(Name = "p")]
	public decimal Price { get; set; }

	[DataMember(Name = "sn")]
	public string StockNumber { get; set; }

	[DataMember(Name = "sid")]
	public long SupplierId { get; set; }

	[DataMember(Name = "d2")]
	public string Description2 { get; set; }

	[DataMember(Name = "g")]
	public string Grade { get; set; }

	[DataMember(Name = "pm")]
	public string PriceMethod { get; set; }

	[DataMember(Name = "pdl")]
	public string PrimaryDamageLocation { get; set; }

	[DataMember(Name = "pdt")]
	public string PrimaryDamageType { get; set; }

	[DataMember(Name = "pdu")]
	public decimal PrimaryDamageUnits { get; set; }

	[DataMember(Name = "sdl")]
	public string SecondaryDamageLocation { get; set; }

	[DataMember(Name = "sdt")]
	public string SecondaryDamageType { get; set; }

	[DataMember(Name = "sdu")]
	public decimal SecondaryDamageUnits { get; set; }

	[DataMember(Name = "um")]
	public string UnitOfMeasure { get; set; }

	[DataMember(Name = "vv")]
	public string VehicleVin { get; set; }

	[DataMember(Name = "vy")]
	public string VehicleYear { get; set; }

	[DataMember(Name = "mk")]
	public string VehicleMake { get; set; }

	[DataMember(Name = "vm")]
	public string VehicleModel { get; set; }

	[DataMember(Name = "vmd")]
	public string VehicleModelDescription { get; set; }

	[DataMember(Name = "et")]
	public string VehicleEngineType { get; set; }

	[DataMember(Name = "m")]
	public string VehicleMileage { get; set; }

	public RpsPart()
	{
	}

	public RpsPart(RpsPartRecord partRecord, RpsInterchangeRecord interchangeRecord, LegacyRpsVehicleRecord vehicleRecord)
	{
		Guard.RequireIsNotNull(partRecord, "partRecord");
		PartCode = partRecord.PartCode;
		Description = partRecord.Description;
		InterchangeCode = partRecord.InterchangeCode;
		InterchangeDescription = partRecord.InterchangeDescription;
		DamageHours = partRecord.DamageHours.FromEstimatingHours();
		Price = Math.Round((decimal)partRecord.Price * 1.00m, 2);
		StockNumber = partRecord.StockNumber;
		SupplierId = partRecord.SupplierId;
		Guard.RequireIsNotNull(interchangeRecord, "interchangeRecord");
		Description2 = interchangeRecord.Description;
		Grade = interchangeRecord.Grade;
		PriceMethod = interchangeRecord.PriceMethod;
		PrimaryDamageLocation = interchangeRecord.PrimaryDamageLocation;
		PrimaryDamageType = interchangeRecord.PrimaryDamageType;
		PrimaryDamageUnits = interchangeRecord.PrimaryDamageUnits.FromEstimatingHours();
		SecondaryDamageLocation = interchangeRecord.SecondaryDamageLocation;
		SecondaryDamageType = interchangeRecord.SecondaryDamageType;
		SecondaryDamageUnits = interchangeRecord.SecondaryDamageUnits.FromEstimatingHours();
		UnitOfMeasure = interchangeRecord.UnitOfMeasure;
		Guard.RequireIsNotNull(vehicleRecord, "vehicleRecord");
		VehicleVin = vehicleRecord.Vin;
		VehicleYear = vehicleRecord.Year;
		VehicleMake = vehicleRecord.Make;
		VehicleModel = vehicleRecord.Model;
		VehicleModelDescription = vehicleRecord.ModelDescription;
		VehicleEngineType = vehicleRecord.EngineType;
		VehicleMileage = vehicleRecord.Mileage;
	}

	public RpsPart(RpsPartRecord partRecord, RpsInterchangeRecord interchangeRecord, AvidRpsVehicleRecord vehicleRecord)
	{
		Guard.RequireIsNotNull(partRecord, "partRecord");
		PartCode = partRecord.PartCode;
		Description = partRecord.Description;
		InterchangeCode = partRecord.InterchangeCode;
		InterchangeDescription = partRecord.InterchangeDescription;
		DamageHours = partRecord.DamageHours.FromEstimatingHours();
		Price = Math.Round((decimal)partRecord.Price * 1.00m, 2);
		StockNumber = partRecord.StockNumber;
		SupplierId = partRecord.SupplierId;
		Guard.RequireIsNotNull(interchangeRecord, "interchangeRecord");
		Description2 = interchangeRecord.Description;
		Grade = interchangeRecord.Grade;
		PriceMethod = interchangeRecord.PriceMethod;
		PrimaryDamageLocation = interchangeRecord.PrimaryDamageLocation;
		PrimaryDamageType = interchangeRecord.PrimaryDamageType;
		PrimaryDamageUnits = interchangeRecord.PrimaryDamageUnits.FromEstimatingHours();
		SecondaryDamageLocation = interchangeRecord.SecondaryDamageLocation;
		SecondaryDamageType = interchangeRecord.SecondaryDamageType;
		SecondaryDamageUnits = interchangeRecord.SecondaryDamageUnits.FromEstimatingHours();
		UnitOfMeasure = interchangeRecord.UnitOfMeasure;
		Guard.RequireIsNotNull(vehicleRecord, "vehicleRecord");
		VehicleVin = vehicleRecord.Vin;
		VehicleYear = vehicleRecord.Year;
		VehicleMake = vehicleRecord.Make;
		VehicleModel = vehicleRecord.Model;
		VehicleModelDescription = vehicleRecord.ModelDescription;
		VehicleEngineType = vehicleRecord.EngineType;
		VehicleMileage = vehicleRecord.Mileage;
	}
}
