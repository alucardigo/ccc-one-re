using System.Collections.Generic;
using System.Threading;
using System.Threading.Tasks;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.DomainObjects.Vehicle;

namespace CCC.Touch.Estimating.Services;

public interface IWorkfileMotorChapterService
{
	bool IsMotorChapterLoaded { get; }

	bool HasRepairMethods { get; }

	MotorChapterSearchOptions SearchOptions { get; }

	IEnumerable<MotorPart> Parts { get; }

	string SafeGetMotorChapterFallbackId(List<IDataBundleIdentifier> dataBundleIdentifiers, string motorChapterId);

	Task CheckSimulateOecPartPricesAsync();

	Task SetSupplementalMotorPartPricesAsync(List<SupplementalMotorPart> supplementalMotorParts);

	Task<MotorGroup> GetSingleGroupAsync(MotorGroupPrimaryKey groupPrimaryKey);

	Task<MotorSubGroup> GetSingleSubGroupAsync(MotorGroupPrimaryKey groupPrimaryKey, MotorSubGroupPrimaryKey subGroupPrimaryKey);

	Task<IMotorChapterContext> GetMotorChapterContextAsync();

	Task<IEnumerable<MotorGroup>> GetGroupsAsync();

	Task<IEnumerable<MotorSubGroup>> GetSubGroupsAsync(MotorGroupPrimaryKey groupPrimaryKey);

	Task<string> GetGroupDescriptionAsync(MotorGroupPrimaryKey groupPrimaryKey);

	Task<string> GetSubGroupDescriptionAsync(MotorSubGroupPrimaryKey subGroupPrimaryKey);

	Task<IEnumerable<MotorGroup>> GetDistinctGroupsAsync(List<MotorPart> motorParts);

	Task<IEnumerable<MotorSubGroup>> GetDistinctSubGroupsAsync(List<MotorPart> motorParts);

	Task<IEnumerable<MotorPart>> GetPartsAsync(MotorSubGroupPrimaryKey subGroupPrimaryKey);

	Task<SearchPartResult[]> SearchAsync(string searchText, CancellationToken cancellationToken);

	Task<string> GetFootNotesAsync(short noteID);

	Task<string> GetHeadNotesAsync(IEstimateLine estimateLine);

	Task<MotorGraphic> GetGraphicAsync(string artId);

	Task<List<short>> GetImpactPointGroupIdAsync(string vehicleType, PointOfImpact pointOfImpact);

	Task<short?> TryGetPartCalloutIdAsync(IEstimateLineProperty lineProperties);

	Task<IEnumerable<MotorPart>> TryGetPartsAsync(IEstimateLineProperty lineProperties);

	Task<MotorSubGroup> TryGetSubGroupAsync(IEstimateLineProperty lineProperties);

	Task<MotorPart> TryGetPartAsync(IEstimateLineProperty lineProperties);

	Task<MotorPart> TryGetPartFirstOrDefaultAsync(IEstimateLineProperty lineProperties);

	Task<List<MotorRacedOperation>> GetRacedOperationsAsync(short vehicleYear, List<short> racedGroupId, string locationId = null);

	Task<string> GetRacedOperationNoteAsync(short racedNoteId);

	Task<List<MotorRacedOperation>> GetRacedAddOperationsAsync(short vehicleYear, short racedGroupId, string locationId = null);

	Task<MotorChapterOrigin> GetMotorChapterOriginAsync();

	Task<List<MotorPart>> TryGetComponentMotorPartsForAssemblyMotorPart(MotorPart motorPart);
}
