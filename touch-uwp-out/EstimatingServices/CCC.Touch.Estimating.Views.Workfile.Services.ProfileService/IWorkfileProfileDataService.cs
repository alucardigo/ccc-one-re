using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Profiles;

namespace CCC.Touch.Estimating.Views.Workfile.Services.ProfileService;

public interface IWorkfileProfileDataService
{
	string ClaimOfficeCodeOverride { set; }

	bool UseRepairFacilityOverClaimOffice { set; }

	Task<WorkfileProfileDataService.GetFeatureResult> GetFeatureAsync(ConfigurableFeatureId featureId);

	Task<WorkfileProfileDataService.GetFeatureResult> GetCCCFeatureAsync(ConfigurableFeatureId featureId);

	Task<ProfileComponentParameters> GetProfileComponentParamatersAsync(ProfileType profileType, ProfileComponentType profileComponentType);

	Task<List<ClaimOfficeDisplay>> GetClaimOfficesAsync(string routingCompanyCode, bool includeMissingClaimOffice = true);

	Task<bool> IsFeatureEnabledAsync(ConfigurableFeatureId featureId);

	Task<bool> IsProfileRuleEnabledAsync(ProfileRules ruleId, bool includeRepairFacility = false);

	Task<object> GetRuleValueOrDefaultAsync(ProfileRules ruleId, bool useRepairFacility = false);

	Task<TComponentType> GetComponentOrDefaultAsync<TComponentType>(ProfileType profileType) where TComponentType : class;

	Task<TComponentType> GetComponentAsync<TComponentType>(ProfileType profileType) where TComponentType : class;

	Task<List<TComponentType>> GetComponentForAllClaimOfficesAsync<TComponentType>() where TComponentType : class;

	Task<bool> SearchClaimOfficesByAddressAsync();
}
