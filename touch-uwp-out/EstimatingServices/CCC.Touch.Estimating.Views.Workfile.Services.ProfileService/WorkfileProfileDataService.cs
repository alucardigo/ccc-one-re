using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Profiles;
using CCC.Touch.DomainObjects.Workfile;
using CCC.Touch.Estimating.Messages;
using CCC.Touch.Estimating.Serialization.PathwaysXml;
using CCC.Touch.Estimating.Services;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Views.Workfile.Services.ProfileService;

public sealed class WorkfileProfileDataService : WorkfileServiceBase, IWorkfileProfileDataService
{
	public sealed class GetFeatureResult
	{
		public bool FeatureExists => Feature != null;

		public ConfigurableFeatureProfileElement Feature { get; set; }
	}

	private string _claimOfficeCodeOverride;

	private bool _useRepairFacilityOverClaimOffce;

	private static readonly Dictionary<Type, ProfileComponentType> _dontOverrideClaimOfficeDefinition;

	public string ClaimOfficeCodeOverride
	{
		set
		{
			_claimOfficeCodeOverride = value;
		}
	}

	public bool UseRepairFacilityOverClaimOffice
	{
		set
		{
			_useRepairFacilityOverClaimOffce = value;
		}
	}

	static WorkfileProfileDataService()
	{
		_dontOverrideClaimOfficeDefinition = new Dictionary<Type, ProfileComponentType>();
		_dontOverrideClaimOfficeDefinition.Add(typeof(OtherChargesProfileComponent), ProfileComponentType.OtherChargesTable);
		_dontOverrideClaimOfficeDefinition.Add(typeof(PartCodesProfileComponent), ProfileComponentType.PartCodeTable);
		_dontOverrideClaimOfficeDefinition.Add(typeof(PredefinedEventsProfileComponent), ProfileComponentType.PredefinedEventsTable);
	}

	public WorkfileProfileDataService(IContainer container)
		: base(container)
	{
		Messenger.Subscribe(this, (WorkfileProfileDataService target, InsuranceUpdatedMessage message) => target.onInsuranceUpdatedMessageReceivedAsync(message)).RegisterWith(this);
	}

	private async Task onInsuranceUpdatedMessageReceivedAsync(InsuranceUpdatedMessage insuranceUpdatedMessage)
	{
		Guard.RequireIsNotNull(insuranceUpdatedMessage, "insuranceUpdatedMessage");
		Guard.RequireIsNotNull(insuranceUpdatedMessage.InsuranceContact, "InsuranceContact");
		if (_claimOfficeCodeOverride.IsNullOrEmpty() && !_useRepairFacilityOverClaimOffce)
		{
			return;
		}
		InsuranceCompany insuranceCompany = insuranceUpdatedMessage.InsuranceContact.InsuranceData.InsuranceCompany;
		ClaimOffice claimOffice = insuranceUpdatedMessage.InsuranceContact.InsuranceData.ClaimOffice;
		if (insuranceCompany == null || string.IsNullOrWhiteSpace(insuranceCompany.CompanyCode) || claimOffice == null || string.IsNullOrWhiteSpace(claimOffice.ClaimOfficeID))
		{
			_claimOfficeCodeOverride = null;
			_useRepairFacilityOverClaimOffce = false;
			return;
		}
		IWorkfileLocationService workfileLocationService = Container.Resolve<IWorkfileLocationService>();
		if (await Container.Resolve<IProfileDataService>().GetComponentAsync<ProfileOfficeInformationComponent>(new ProfileComponentParameters(ProfileType.ClaimOffice, insuranceCompany.RoutingCompanyCode, insuranceCompany.CompanyCode, claimOffice.ClaimOfficeID, workfileLocationService.ExternalDlCustId)) != null)
		{
			_claimOfficeCodeOverride = null;
			_useRepairFacilityOverClaimOffce = false;
		}
	}

	public async Task<ProfileComponentParameters> GetProfileComponentParamatersAsync(ProfileType profileType, ProfileComponentType profileComponentType)
	{
		return profileType switch
		{
			ProfileType.InsuranceCompany => await getInsuranceCompanyParametersAsync(profileComponentType), 
			ProfileType.ClaimOffice => await getClaimOfficeParametersAsync(profileComponentType), 
			ProfileType.RepairFacility => await getRepairFacilityParametersAsync(profileComponentType), 
			_ => throw new CCCEnumSwitchException(profileType), 
		};
	}

	public async Task<bool> IsFeatureEnabledAsync(ConfigurableFeatureId featureId)
	{
		IProfileDataService profileService = Container.Resolve<IProfileDataService>();
		InsuranceContact insuranceContact = await Container.Resolve<IWorkfileInsuranceService>().GetInsuranceContactDataAsync();
		bool featureEnabled = false;
		if (insuranceContact.InsuranceData != null && insuranceContact.InsuranceData.InsuranceCompany != null && !string.IsNullOrWhiteSpace(insuranceContact.InsuranceData.InsuranceCompany.CompanyCode))
		{
			ProfileComponentParameters profileComponentParameters = await GetProfileComponentParamatersAsync(ProfileType.InsuranceCompany, ProfileComponentType.ConfigureableFeatures);
			if (profileComponentParameters != null)
			{
				featureEnabled = (await profileService.GetComponentAsync<ConfigurableFeatureProfileComponent>(profileComponentParameters))?.SafeGetConfigurableFeature(featureId).SafeIsForUnitType(UnitType.RF) ?? false;
			}
		}
		return featureEnabled;
	}

	public async Task<GetFeatureResult> GetFeatureAsync(ConfigurableFeatureId featureId)
	{
		IProfileDataService profileService = Container.Resolve<IProfileDataService>();
		InsuranceContact insuranceContact = await Container.Resolve<IWorkfileInsuranceService>().GetInsuranceContactDataAsync();
		GetFeatureResult result = new GetFeatureResult();
		if (insuranceContact.InsuranceData == null || insuranceContact.InsuranceData.InsuranceCompany == null || string.IsNullOrWhiteSpace(insuranceContact.InsuranceData.InsuranceCompany.CompanyCode))
		{
			return result;
		}
		ProfileComponentParameters profileComponentParameters = await GetProfileComponentParamatersAsync(ProfileType.InsuranceCompany, ProfileComponentType.ConfigureableFeatures);
		if (profileComponentParameters == null)
		{
			return result;
		}
		ConfigurableFeatureProfileComponent configurableFeatureProfileComponent = await profileService.GetComponentAsync<ConfigurableFeatureProfileComponent>(profileComponentParameters);
		if (configurableFeatureProfileComponent == null)
		{
			return result;
		}
		ConfigurableFeatureProfileElement configurableFeatureProfileElement = configurableFeatureProfileComponent.SafeGetConfigurableFeature(featureId);
		if (configurableFeatureProfileElement.SafeIsForUnitType(UnitType.RF))
		{
			result.Feature = configurableFeatureProfileElement;
		}
		return result;
	}

	public async Task<GetFeatureResult> GetCCCFeatureAsync(ConfigurableFeatureId featureId)
	{
		IProfileDataService profileDataService = Container.Resolve<IProfileDataService>();
		GetFeatureResult result = new GetFeatureResult();
		ProfileComponentParameters profileComponentParameters = new ProfileComponentParameters(ProfileType.InsuranceCompany, "2", null);
		ConfigurableFeatureProfileComponent configurableFeatureProfileComponent = await profileDataService.GetComponentAsync<ConfigurableFeatureProfileComponent>(profileComponentParameters);
		if (configurableFeatureProfileComponent == null)
		{
			return result;
		}
		ConfigurableFeatureProfileElement configurableFeatureProfileElement = configurableFeatureProfileComponent.SafeGetConfigurableFeature(featureId);
		if (configurableFeatureProfileElement.SafeIsForUnitType(UnitType.RF))
		{
			result.Feature = configurableFeatureProfileElement;
		}
		return result;
	}

	public async Task<bool> IsProfileRuleEnabledAsync(ProfileRules ruleId, bool includeRepairFacility = false)
	{
		bool ruleEnabled = false;
		IProfileComponentFactory<ProfileRulesProfileComponent> profileFactory = Container.Resolve<IProfileComponentFactory<ProfileRulesProfileComponent>>();
		if (includeRepairFacility)
		{
			ProfileRulesProfileComponent profileRulesProfileComponent = await profileFactory.CreateAsync(null, ProfileType.RepairFacility);
			if (profileRulesProfileComponent != null)
			{
				ruleEnabled = profileRulesProfileComponent.GetRuleValueOrDefault(ruleId, ruleEnabled);
			}
		}
		if (!ruleEnabled)
		{
			ProfileRulesProfileComponent profileRulesProfileComponent2 = await profileFactory.CreateAsync(null, ProfileType.InsuranceCompany);
			if (profileRulesProfileComponent2 != null)
			{
				ruleEnabled = profileRulesProfileComponent2.GetRuleValueOrDefault(ruleId, ruleEnabled);
			}
		}
		return ruleEnabled;
	}

	public async Task<List<ClaimOfficeDisplay>> GetClaimOfficesAsync(string routingCompanyCode, bool includeMissingClaimOffice = true)
	{
		IProfileDataService profileDataService = Container.Resolve<IProfileDataService>();
		IWorkfileLocationService workfileLocationService = Container.Resolve<IWorkfileLocationService>();
		if (routingCompanyCode.IsNullOrEmpty())
		{
			return new List<ClaimOfficeDisplay>();
		}
		List<ClaimOfficeDisplay> claimOffices = await profileDataService.GetClaimOffices(routingCompanyCode, workfileLocationService.ExternalDlCustId.ToString());
		InsuranceContact insuranceContact = await Container.Resolve<IWorkfileInsuranceService>().GetInsuranceContactDataAsync();
		if (includeMissingClaimOffice && insuranceContact.InsuranceData != null && insuranceContact.InsuranceData.ClaimOffice != null && !string.IsNullOrEmpty(insuranceContact.InsuranceData.ClaimOffice.ClaimOfficeID))
		{
			ClaimOfficeDisplay newClaimOffice = new ClaimOfficeDisplay(insuranceContact.InsuranceData.ClaimOffice.ClaimOfficeID, insuranceContact.InsuranceData.ClaimOffice.OfficeName.IsNullOrEmpty() ? insuranceContact.InsuranceData.ClaimOffice.ClaimOfficeID : insuranceContact.InsuranceData.ClaimOffice.OfficeName, routingCompanyCode);
			if (!claimOffices.Exists((ClaimOfficeDisplay x) => x.CarrierCode == newClaimOffice.CarrierCode && x.Code == newClaimOffice.Code))
			{
				claimOffices.Add(newClaimOffice);
			}
		}
		return claimOffices;
	}

	public async Task<object> GetRuleValueOrDefaultAsync(ProfileRules ruleId, bool useRepairFacility = false)
	{
		InsuranceContact insuranceContact = await Container.Resolve<IWorkfileInsuranceService>().GetInsuranceContactDataAsync();
		IProfileComponentFactory<ProfileRulesProfileComponent> profileFactory = Container.Resolve<IProfileComponentFactory<ProfileRulesProfileComponent>>();
		if (useRepairFacility)
		{
			ProfileRulesProfileComponent profileRulesProfileComponent = await profileFactory.CreateAsync(null, ProfileType.RepairFacility);
			if (profileRulesProfileComponent != null)
			{
				return profileRulesProfileComponent.GetRuleValueOrDefault<object>(ruleId);
			}
		}
		if (insuranceContact.IsExternalAssignment())
		{
			ProfileRulesProfileComponent profileRulesProfileComponent2 = await profileFactory.CreateAsync(null, ProfileType.InsuranceCompany);
			if (profileRulesProfileComponent2 != null)
			{
				return profileRulesProfileComponent2.GetRuleValueOrDefault<object>(ruleId);
			}
		}
		return null;
	}

	public async Task<TComponentType> GetComponentAsync<TComponentType>(ProfileType profileType) where TComponentType : class
	{
		if (profileType == ProfileType.ClaimOffice && _useRepairFacilityOverClaimOffce && !UseClaimOfficeProfile<TComponentType>())
		{
			profileType = ProfileType.RepairFacility;
		}
		IProfileDataService profileService = Container.Resolve<IProfileDataService>();
		ProfileComponentType componentType = profileService.GetComponentType<TComponentType>();
		ProfileComponentParameters profileComponentParameters = await GetProfileComponentParamatersAsync(profileType, componentType);
		return (profileComponentParameters == null) ? null : (await profileService.GetComponentAsync<TComponentType>(profileComponentParameters));
	}

	public async Task<TComponentType> GetComponentOrDefaultAsync<TComponentType>(ProfileType profileType) where TComponentType : class
	{
		if (profileType == ProfileType.ClaimOffice && _useRepairFacilityOverClaimOffce && !UseClaimOfficeProfile<TComponentType>())
		{
			profileType = ProfileType.RepairFacility;
		}
		IProfileDataService profileService = Container.Resolve<IProfileDataService>();
		ProfileComponentType componentType = profileService.GetComponentType<TComponentType>();
		ProfileComponentParameters profileComponentParameters = await GetProfileComponentParamatersAsync(profileType, componentType);
		return (profileComponentParameters == null) ? null : (await profileService.GetComponentOrDefaultAsync<TComponentType>(profileComponentParameters));
	}

	private bool UseClaimOfficeProfile<TComponentType>() where TComponentType : class
	{
		return _dontOverrideClaimOfficeDefinition.ContainsKey(typeof(TComponentType));
	}

	public async Task<List<TComponentType>> GetComponentForAllClaimOfficesAsync<TComponentType>() where TComponentType : class
	{
		IProfileDataService profileService = Container.Resolve<IProfileDataService>();
		ProfileComponentType componentType = profileService.GetComponentType<TComponentType>();
		ProfileComponentParameters profileComponentParameters = await GetProfileComponentParamatersAsync(ProfileType.ClaimOffice, componentType);
		return (profileComponentParameters == null) ? new List<TComponentType>() : (await profileService.GetComponentForAllClaimOfficesAsync<TComponentType>(profileComponentParameters));
	}

	public async Task<bool> SearchClaimOfficesByAddressAsync()
	{
		ContactAddress workfileAddress = (await Container.Resolve<IPathwaysXmlManager>().ConstructAsync<AdminComp>()).InsuranceData.ClaimOffice.AddressList.FirstOrDefault();
		if (workfileAddress.StreetAddress.SafeTrim().IsNullOrEmpty())
		{
			return false;
		}
		foreach (ProfileOfficeInformationComponent item in await GetComponentForAllClaimOfficesAsync<ProfileOfficeInformationComponent>())
		{
			if (string.Equals(item.Address.StreetAddress.SafeTrim(), workfileAddress.StreetAddress.SafeTrim(), StringComparison.CurrentCultureIgnoreCase))
			{
				_claimOfficeCodeOverride = item.VantiveCode;
				return true;
			}
		}
		return false;
	}

	private async Task<ProfileComponentParameters> getInsuranceCompanyParametersAsync(ProfileComponentType profileComponentType)
	{
		InsuranceContact insuranceContact = await Container.Resolve<IWorkfileInsuranceService>().GetInsuranceContactDataAsync();
		ProfileComponentParameters result = null;
		if (insuranceContact.InsuranceData != null && insuranceContact.InsuranceData.InsuranceCompany != null)
		{
			result = new ProfileComponentParameters(ProfileType.InsuranceCompany, insuranceContact.InsuranceData.InsuranceCompany.RoutingCompanyCode, insuranceContact.InsuranceData.InsuranceCompany.CompanyCode);
		}
		return result;
	}

	private async Task<ProfileComponentParameters> getClaimOfficeParametersAsync(ProfileComponentType profileComponentType)
	{
		InsuranceContact insuranceContact = await Container.Resolve<IWorkfileInsuranceService>().GetInsuranceContactDataAsync();
		IWorkfileLocationService workfileLocationService = Container.Resolve<IWorkfileLocationService>();
		if (insuranceContact.InsuranceData != null && insuranceContact.InsuranceData.InsuranceCompany != null && insuranceContact.InsuranceData.ClaimOffice != null && !string.IsNullOrEmpty(insuranceContact.InsuranceData.ClaimOffice.ClaimOfficeID))
		{
			return new ProfileComponentParameters(ProfileType.ClaimOffice, insuranceContact.InsuranceData.InsuranceCompany.RoutingCompanyCode, insuranceContact.InsuranceData.InsuranceCompany.CompanyCode, _claimOfficeCodeOverride.IsNullOrEmpty() ? insuranceContact.InsuranceData.ClaimOffice.ClaimOfficeID : _claimOfficeCodeOverride, workfileLocationService.ExternalDlCustId);
		}
		return null;
	}

	private Task<ProfileComponentParameters> getRepairFacilityParametersAsync(ProfileComponentType profileComponentType)
	{
		IWorkfileLocationService workfileLocationService = Container.Resolve<IWorkfileLocationService>();
		return Task.FromResult(new ProfileComponentParameters(ProfileType.RepairFacility, "", "", "", workfileLocationService.ExternalLocationId));
	}
}
