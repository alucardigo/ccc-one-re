namespace CCC.Touch.DomainObjects.Rules;

public sealed class RefinishRules
{
	public short MaxClearCoatHours { get; set; }

	public CalculateClearCoatMaterial ClearCoatMaterials { get; set; }

	public PaintSuppliesRate PaintSuppliesRateIncludes { get; set; }

	public int MaxOneStagePaintSupplies { get; set; }

	public int MaxTwoStagePaintSupplies { get; set; }

	public int MaxThreeStagePaintSupplies { get; set; }

	public int MaxTwoTonePaintSupplies { get; set; }

	public RefinishRules()
	{
		MaxClearCoatHours = 25;
		ClearCoatMaterials = CalculateClearCoatMaterial.ActualHours;
		PaintSuppliesRateIncludes = PaintSuppliesRate.PaintAndMaterials;
		MaxOneStagePaintSupplies = 0;
		MaxTwoStagePaintSupplies = 0;
		MaxThreeStagePaintSupplies = 0;
		MaxTwoTonePaintSupplies = 0;
	}

	public RefinishRules Clone()
	{
		return (RefinishRules)MemberwiseClone();
	}
}
