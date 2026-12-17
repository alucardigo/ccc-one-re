using CCC.Touch.DomainObjects.Labor;
using CCC.Touch.DomainObjects.Parts;

namespace CCC.Touch.DomainObjects.Estimating.Utility;

public static class EstimateLookupUtility
{
	public static bool IsAppearanceAllow(ChargeType chargeType)
	{
		if (chargeType == ChargeType.AA)
		{
			return true;
		}
		return false;
	}

	public static bool IsBetterment(ChargeType chargeType)
	{
		if (chargeType == ChargeType.OTBE)
		{
			return true;
		}
		return false;
	}

	public static bool IsAppearanceAllow(AdditionalCostType addtionalCostType)
	{
		if (addtionalCostType == AdditionalCostType.OTAA)
		{
			return true;
		}
		return false;
	}

	public static bool IsHazardousWaste(AdditionalCostType additionalCostType)
	{
		if (additionalCostType == AdditionalCostType.MAHW)
		{
			return true;
		}
		return false;
	}

	public static bool IsStorage(AdditionalCostType additionalCostType)
	{
		if (additionalCostType == AdditionalCostType.OTST)
		{
			return true;
		}
		return false;
	}

	public static bool IsTowing(AdditionalCostType additionalCostType)
	{
		if (additionalCostType == AdditionalCostType.OTTW)
		{
			return true;
		}
		return false;
	}

	public static bool IsRefinish(LaborType laborType)
	{
		if (laborType == LaborType.LAR)
		{
			return true;
		}
		return false;
	}

	public static bool IsPaint(MaterialType materialType)
	{
		return materialType switch
		{
			MaterialType.MAPA => true, 
			MaterialType.MA2S => true, 
			MaterialType.MA3S => true, 
			MaterialType.MABL => true, 
			_ => false, 
		};
	}

	public static bool IsSublet(PartType partType, OperationType operationType)
	{
		if (partType != PartType.PAS)
		{
			return operationType == OperationType.OP16;
		}
		return true;
	}

	public static bool IsSubletPart(PartType partType)
	{
		return partType == PartType.PAS;
	}

	public static bool IsSubletOperation(OperationType operationType)
	{
		return operationType == OperationType.OP16;
	}

	public static PartType GetSubletType()
	{
		return PartType.PAS;
	}

	public static LaborType GetRefinishType()
	{
		return LaborType.LAR;
	}

	public static MaterialType GetPaintMaterialType()
	{
		return MaterialType.MAPA;
	}

	public static MaterialType GetBlendMaterialType()
	{
		return MaterialType.MABL;
	}

	public static ChargeType GetBettermentType()
	{
		return ChargeType.OTBE;
	}
}
