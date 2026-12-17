namespace CCC.Touch.DomainObjects.Quote;

public interface IVendorQuoteItemRecycledAttributes
{
	string PartId { get; set; }

	string StockNumber { get; set; }

	string InterchangeCode { get; set; }

	string InterchangeDescription { get; set; }

	string VehicleVin { get; set; }

	int? VehicleYear { get; set; }

	string VehicleMakeCode { get; set; }

	string VehicleMakeName { get; set; }

	string VehicleModelCode { get; set; }

	string VehicleModelDescription { get; set; }

	string VehicleEngineTypeName { get; set; }

	string VehicleBodyStyleName { get; set; }

	long? VehicleMileage { get; set; }

	string VehiclePaintCode { get; set; }

	string VehicleTrimCode { get; set; }

	string PartGrade { get; set; }

	string PartCondition { get; set; }

	string PrimaryDamageLocation { get; set; }

	string PrimaryDamageCode { get; }

	string PrimaryDamageType { get; set; }

	decimal? PrimaryDamageUnits { get; set; }

	string SecondaryDamageCode { get; }

	string SecondaryDamageLocation { get; set; }

	string SecondaryDamageType { get; set; }

	decimal? SecondaryDamageUnits { get; set; }

	string AssemblyIndicator { get; set; }

	decimal? CoreCharge { get; set; }

	long? PartMileage { get; set; }

	string PartYear { get; set; }

	string WarrantyType { get; set; }

	decimal DamageHours { get; set; }

	short PartCode { get; set; }

	string PriceMethod { get; set; }

	string UnitOfMeasure { get; set; }
}
