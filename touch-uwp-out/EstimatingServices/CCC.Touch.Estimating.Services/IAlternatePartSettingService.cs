using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Aftermarket;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

namespace CCC.Touch.Estimating.Services;

public interface IAlternatePartSettingService
{
	Task<List<string>> GetDisplayDesignations(string carrierCode, IPartDesignation designations);

	Task<EstimatePartType> GetPartType(string apsPartType, PartTypeCode partTypeCode);

	Task<AftermarketPartStatus> GetPartStatus(string carrierCode, string apsPartType, IPartDesignation designations);
}
