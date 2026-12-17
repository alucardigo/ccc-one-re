using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Profiles;

namespace CCC.Touch.Estimating.Services;

public interface IProfileDataService
{
	Task BeginUpdateCheckAsync();

	Task SuspendUpdateCheckAsync();

	Task UpdateProfilesAsync(int locationId);

	ProfileComponentType GetComponentType<TComponentType>() where TComponentType : class;

	Task<TComponentType> GetComponentOrDefaultAsync<TComponentType>(ProfileComponentParameters profileComponentParameters) where TComponentType : class;

	Task<TComponentType> GetComponentAsync<TComponentType>(ProfileComponentParameters profileComponentParameters) where TComponentType : class;

	Task<List<ClaimOfficeDisplay>> GetClaimOffices(string routingCompanyCode, string ownerId);

	Task<List<TComponentType>> GetComponentForAllClaimOfficesAsync<TComponentType>(ProfileComponentParameters profileComponentParameters) where TComponentType : class;

	Task<bool> IsRepairFacilityProfileAvailableAsync();
}
