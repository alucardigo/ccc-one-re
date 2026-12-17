using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Workfile;
using CCC.Touch.Estimating.Services.RatesService;

namespace CCC.Touch.Estimating.Services;

public interface IWorkfileRatesService
{
	RatesComp CurrentRates { get; }

	Task<RatesComp> GetRatesCompAsync();

	ChargeCategory GetChargeCategory(ChargeCategorySubType type);

	Task<List<RateTableInfo>> ReadAllRatesFromProfilesAsync();

	Task<List<PdrMatrixInfo>> ReadAllMatricesFromProfilesAsync();

	Task<bool> UpdateRatesForClaimOfficeChangeAsync(ClaimType claimType, EstimateType effectiveStage, EstimateType currentEstimateStage);

	Task<bool> SaveUpperRangeDataAsync(EstimateType estimateStage, EstimateType currentEstimateStage, PanelType panelType, int rowNumber, int changedValue);

	Task<bool> SaveMatrixDataAsync(EstimateType estimateStage, EstimateType currentEstimateStage, PanelType panelType, int rowNumber, int columnNumber, string changedValue);

	Task<bool> SetupMatrixForUpdateAsync(EstimateType estimateStage, EstimateType currentEstimateStage, PanelType panelType);

	Task<bool> SaveChargeTypeAsync(EstimateType estimateStage, EstimateType currentEstimateStage, PanelType panelType, bool resetTaxable, bool taxable, bool clearMatrixValues, PdrChargeType chargeType);

	Task<bool> UpdatePdrMatrixAsync(MatrixStruct matrixStruct, EstimateType estimateStage, EstimateType currentEstimateStage);

	Task<bool> CreateChargeCategoryAsync(ChargeCategoryType chargeType, ApplicableTax applicableTax, EstimateType estimateStage, EstimateType currentEstimateStage, string chargeCategoryLabel, decimal chargeRate);

	Task<bool> SaveChargeCategoryAsync(ChargeCategoryType chargeType, ChargeCategorySubType chargeSubType, ApplicableTax applicableTax, EstimateType estimateStage, EstimateType currentEstimateStage, string chargeCategoryLabel, decimal chargeRate);

	Task<bool> SavePartsMarkupAsync(decimal markup, EstimateType estimateStage, EstimateType currentEstimateStage);

	Task<bool> SaveDiscountRateAsync(decimal markup, EstimateType estimateStage, EstimateType currentEstimateStage, bool isByPercent);

	Task<bool> UpdateRateOfHistoryAsync(RateHistoryType rateHistoryType, EstimateType estimateStage, EstimateType currentEstimateStage, bool isByPercent, decimal rate);

	Task<bool> SaveChargeCategoryDiscountAsync(ChargeCategorySubType chargeSubType, EstimateType estimateStage, EstimateType currentEstimateStage, decimal rate);

	Task<bool> SaveTaxRateAsync(TaxType taxType, EstimateType estimateStage, EstimateType currentEstimateStage, decimal rate, bool applicable);

	Task<bool> AddTaxTierAsync(TaxType taxType, EstimateType estimateStage, EstimateType currentEstimateStage, decimal bottom, decimal percent, decimal surcharge);

	Task<bool> SaveTaxTierAsync(TaxType taxType, EstimateType estimateStage, EstimateType currentEstimateStage, decimal bottom, decimal percent, decimal surcharge, int rowIndex);

	Task<bool> RemoveTaxTierAsync(TaxType taxType, EstimateType estimateStage, EstimateType currentEstimateStage, decimal bottom);

	Task<bool> SaveAllowTierTaxAsync(EstimateType estimateStage, EstimateType currentEstimateStage, bool allowTierTax);

	Task<bool> ApplyRatesRetroactiveAsync(EstimateType estimateStage, EstimateType currentEstimateStage);

	Task<bool> UpdateRatesAsync(RateStruct rateStruct, RateSourceType rateSourceType, EstimateType estimateStage, EstimateType currentEstimateStage);

	Task<decimal?> GetRateOfHistoryAsync(RateHistoryType rateHistoryType, EstimateType estimateStage, EstimateType currentEstimateStage);

	Task<RateItem> GetRateHistoryItemAsync(RateHistoryType rateHistoryType, EstimateType estimateStage, EstimateType currentEstimateStage);

	Tax GetTax(TaxType taxType);
}
