using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.OecPricing;
using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.DomainObjects.ReferenceData;
using CCC.Touch.DomainObjects.ReferenceData.Bundle;
using CCC.Touch.DomainObjects.Worker;
using CCC.Touch.DomainObjects.WorkerTask;

namespace CCC.Touch.Estimating.Services;

public interface IReferenceDataService
{
	Task<ClientUrl> GetRepairMethodsUrlAsync(bool unabridged);

	Task<string> GetSipUrlAsync();

	Task<ClientUrl> GetClientUrlAsync(ClientUrlType clientUrlType);

	Task<string> GetPncDescription(short pnc);

	Task<StandardGroup> GetGroupAsync(short groupId);

	Task<List<RpsSupplier>> GetRpsSuppliersAsync();

	Task<List<StandardGroupSequence>> GetStandardGroupSequenceListAsync();

	Task<PaintOverlapDeduction> GetPaintOverlapDeductionAsync();

	Task<RefinishStagesData> GetRefinishStagesDataAsync();

	Task<string> GetRacedGuideNoteAsync();

	Task<List<PoiGroupList>> GetPoiGroupMapAsync(string vehicleType);

	Task<List<RacedGroup>> GetRacedGroups(short groupId, short subGroupId, short componentId, short? attachmentId = null, string locationId = null);

	Task<List<RacedGroupStandardOperation>> GetRacedStandardOperationsAsync(short racedGroupId);

	Task<List<RacedGroupAsaOperation>> GetRacedAsaOperationsAsync(short racedGroupId);

	Task<RepairFacilityReferenceData> GetRepairFacilityReferenceDataAsync(int repairFacilityId);

	Task<WorkerTaskType[]> GetWorkerTaskTypesAsync();

	Task<VehicleRecallMake[]> GetVehicleRecallMakesAsync();

	Task UpsertSerivceWritersAsync(int repairFacilityId, List<WorkerSimple> serviceWriters);

	Task<bool> IsDataAvailableAsync(bool cacheOnly = false);

	Task<T> GetSingleOrDefaultAsync<T>(T defaultValue = default(T)) where T : IReferenceData;

	Task<DateTime> GetServerTimeAsync();

	Task<List<OecInsuranceMap>> GetOecInsuranceMapAsync();

	Task<List<OecInsuranceSettingsMap>> GetOecInsuranceSettingsMapAsync();

	Task<List<OecEnabledMakeMap>> GetOecEnabledMakesAsync();

	Task<OecInsuranceSettings> GetOecInsuranceSettingAsync(string cccInsuranceRoutingCompanyCode);

	Task<OecEnabledMakeMap> GetOecEnabledMakeAsync(string cccMakeCode);

	Task<bool> IsRepairOrderCreationDisabledCheckActive();

	Task<IEnumerable<RmUnabridgedMake>> GetUnabridgedMakesAsync();
}
