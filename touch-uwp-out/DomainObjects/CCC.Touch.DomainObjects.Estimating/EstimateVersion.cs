using CCC.Touch.Framework;

namespace CCC.Touch.DomainObjects.Estimating;

public sealed class EstimateVersion
{
	public string DisplayName
	{
		get
		{
			switch (Type)
			{
			case EstimateType.Estimate:
				if (!IsLocked)
				{
					return "Preliminary Estimate";
				}
				return "Estimate of Record";
			case EstimateType.RelatedPriorDamage:
				return "Related Prior Damage";
			case EstimateType.Supplement:
				return $"Supplement of Record {101 - Id}";
			case EstimateType.TotalLoss:
				return "Total Loss";
			case EstimateType.UnrelatedPriorDamage:
				return "Unrelated Prior Damage";
			default:
				throw new CCCEnumSwitchException(Type);
			}
		}
	}

	public int Id { get; set; }

	public bool IsLocked { get; set; }

	public bool IsValidId
	{
		get
		{
			switch (Id)
			{
			case 10:
				return true;
			case 30:
				return true;
			case 40:
				return true;
			case 51:
				return true;
			default:
				if (Id - 100 > 0 && Id - 100 <= 99)
				{
					return true;
				}
				return false;
			}
		}
	}

	public EstimateType Type
	{
		get
		{
			EstimateType result = EstimateType.Default;
			switch (Id)
			{
			case 10:
				result = EstimateType.UnrelatedPriorDamage;
				break;
			case 30:
				result = EstimateType.RelatedPriorDamage;
				break;
			case 40:
				result = EstimateType.TotalLoss;
				break;
			default:
				if (Id - 50 == 1)
				{
					result = EstimateType.Estimate;
				}
				else if (Id - 100 > 0 && Id - 100 <= 99)
				{
					result = EstimateType.Supplement;
				}
				break;
			}
			return result;
		}
	}

	public EstimateVersion()
	{
		Id = 0;
	}

	public EstimateVersion(short estimateVersionId)
	{
		Id = estimateVersionId;
	}

	public EstimateVersion(EstimateType estimateType)
	{
		Id = (int)estimateType;
	}
}
