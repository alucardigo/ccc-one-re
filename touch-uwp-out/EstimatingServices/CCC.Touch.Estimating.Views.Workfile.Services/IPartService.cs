using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Aftermarket;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.DomainObjects.Quotes;
using CCC.Touch.DomainObjects.Shopping;
using CCC.Touch.DomainObjects.Vendor;
using CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

namespace CCC.Touch.Estimating.Views.Workfile.Services;

public interface IPartService
{
	Task<List<AftermarketPartStatus>> GetPartStatusAsync();

	Task<PartSupplier> GetVendorDataAsync(EstimatePartType partType, int? supplierId, string supplierName, ShippingLocation defaultShippingLocation);

	Task<AftermarketSupplier> GetSupplierByIdAsync(int supplierId);

	Task<List<AftermarketSupplier>> GetDealerSuppliersAsync(int dealerId);

	Task<bool> HasPartsAsync(MotorPart motorPart);

	Task<bool> HasPartsAsync(IEstimateLine estimateLine);

	Task<bool> CheckRpsAllowedAsync();

	Task<ShoppingPartBase[]> GetAllByPartNumberAsync(MotorPart motorPart);

	Task<string> GetRacedGuideNoteAsync();

	Task<CheckoutQuoteResponse> GetVendorQuotesAsync(IEnumerable<ProcurementVendorData> vendors, IEnumerable<QuoteRequestItem> requestItems);

	Task<CheckoutQuoteResponse> GetVendorQuoteAsync(ProcurementVendorData vendor, IEnumerable<QuoteRequestItem> requestItems);

	Task<GetQuoteResult> GetQuotePartsAsync(QuoteRequestItem reqest, IObserver<IEnumerable<QuotePartBase>> quotePartObserver, IEnumerable<IShoppingPartInfo> shoppingItems);

	Task<List<RacedOperation>> GetRacedOperationsAsync(MotorPart motorPart);

	Task<List<IRacedGroupAddOperation>> GetRacedAddOperationsAsync(MotorPart motorPart, RacedOperation racedOperation);

	Task<List<ProcurementVendorData>> GetProcurementVendorsAsync(bool filterByZipCodeRange = false, bool onlyPreferredOemVendors = true);

	Task<List<ProcurementVendorData>> GetPreferredOemVendorsAsync();

	Task<List<ProcurementVendorData>> GetOemVendorsAsync(List<VendorData> oemVendors);

	Task<List<ProcurementVendorData>> GetProcurementVendorLocationsAsync(bool onlyPreferredOemVendors = true);

	Task<ProcurementVendorData> GetPreferredSupplierByMasterVendorAsync(long quoteId, int masterVendorId, long procurementSupplierId, EstimatePartType partType);

	Task<bool> IsOemVendorAsync(ProcurementVendorData vendor);

	bool IsValidPartNumber(string oemPartNumber);
}
