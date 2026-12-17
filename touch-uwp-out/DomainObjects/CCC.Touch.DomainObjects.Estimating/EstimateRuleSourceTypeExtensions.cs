using CCC.Touch.DomainObjects.Profiles;
using CCC.Touch.Framework;

namespace CCC.Touch.DomainObjects.Estimating;

public static class EstimateRuleSourceTypeExtensions
{
	public static ProfileType? AsNullableProfileType(this EstimateRuleSourceType estimateRuleSourceType)
	{
		return estimateRuleSourceType switch
		{
			EstimateRuleSourceType.ClaimOffice => (ProfileType?)ProfileType.ClaimOffice, 
			EstimateRuleSourceType.RepairFacility => ProfileType.RepairFacility, 
			EstimateRuleSourceType.IaOffice => ProfileType.IAOffice, 
			EstimateRuleSourceType.ContractCustomer => ProfileType.Contract, 
			EstimateRuleSourceType.Unknown => null, 
			_ => throw new CCCEnumSwitchException(estimateRuleSourceType), 
		};
	}
}
