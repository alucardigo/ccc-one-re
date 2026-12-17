using System;
using System.Threading.Tasks;

namespace CCC.Touch.Estimating.Services;

public interface IFeatureRegulatorService
{
	Task<bool> IsAvailableAsync(Guid guid);

	Task DisableClientFeatureAsync(Guid clientFeature);

	Task<bool> IsPartsShoppingHideExtraColumnsAsync();

	Task<bool> IsPartsProcumentEnabledAsync();

	Task<bool> IsCheckoutEnabledAsync();

	Task<bool> IsExternalSupplierQuoteNumberEnabledAsync();

	Task<bool> IsQrCodeWindshieldTagEnabledAsync();

	Task<bool> IsSimultaneousNetworkRequestsEnabledAsync();

	Task<bool> IsDuplicateProfileDeletionEnabledAsync();

	Task<bool> IsFordOecPricingEnabledAsync();

	Task<bool> IsMotorFallbackEnabledAsync();

	Task<bool> IsRFProfileSyncingEnabledAsync();

	Task<bool> IsRepairOrderCreationEnabledAsync();

	Task<bool> IsUnknownPricingAllowed();

	Task<bool> IsUnabridgedRepairMethodsAvailableAsync(string makeCode, short vehicleYear);

	Task<bool> is2kImageSupportEnabled();

	Task<bool> isDmsFeatureAvailable();
}
