using System;

namespace CCC.Touch.DomainObjects.Vehicle;

public class VehicleData
{
	public string BodyStyleCode { get; set; }

	public string BodyStyleName { get; set; }

	public Condition Condition { get; set; }

	public Drivability Drivability { get; set; }

	public string EngineCode { get; set; }

	public string ExteriorColor { get; set; }

	public string ExteriorTrim { get; set; }

	public byte FuelIndicatorValue { get; set; }

	public string ImpactNotes { get; set; }

	public string InteriorColor { get; set; }

	public string InteriorPaintCode { get; set; }

	public string MakeCode { get; set; }

	public int? MileageIn { get; set; }

	public int? MileageOut { get; set; }

	public string ModelName { get; set; }

	public string ModelCode { get; set; }

	public PointOfImpact? PrimaryPointOfImpact { get; set; }

	public string PriorDamageNotes { get; set; }

	public DateTime? ProductionDate { get; set; }

	public PointOfImpact? SecondaryPointOfImpact { get; set; }

	public string State { get; set; }

	public string Vin { get; set; }

	public string VinMessage { get; set; }

	public string VehicleType { get; set; }

	public short? Year { get; set; }

	public string License { get; set; }

	public string GetDescription()
	{
		return VehicleDataUtility.GetDescription(Year, MakeCode, ModelName, BodyStyleCode, EngineCode);
	}

	public override bool Equals(object obj)
	{
		if (!(obj is VehicleData vehicleData))
		{
			return false;
		}
		if (BodyStyleCode == vehicleData.BodyStyleCode && EngineCode == vehicleData.EngineCode && MakeCode == vehicleData.MakeCode && ModelCode == vehicleData.ModelCode)
		{
			int? num = Year;
			int? num2 = vehicleData.Year;
			if (num.GetValueOrDefault() == num2.GetValueOrDefault() && num.HasValue == num2.HasValue && Vin == vehicleData.Vin)
			{
				return true;
			}
		}
		return false;
	}

	public override int GetHashCode()
	{
		return $"{BodyStyleCode}-{EngineCode}-{MakeCode}-{ModelCode}-{Year}-{Vin}".GetHashCode();
	}
}
