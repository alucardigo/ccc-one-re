using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Profiles.Rates;

public class CpmProfileRateComponentRevision
{
	public int ProfileId { get; set; }

	public DateTime ClientLastUpdate { get; set; }

	public string ReferenceId { get; set; }

	public List<CpmProfileRateStruct> RateStructList { get; }

	public List<CpmProfileRateStructTax> RateStructTaxList { get; }

	public List<CpmProfileRateStructChargeCategory> RateStructChargeCategoryList { get; }

	public List<CpmProfileRateStructHistory> RateStructHistoryList { get; }

	public List<CpmProfileRateHistory> RateHistoryList { get; }

	public List<CpmProfileChargeCategoryApplicableTax> ChargeCategoryApplicableTaxList { get; }

	public List<CpmProfileRateHistoryRateCollection> RateHistoryRateCollectionList { get; }

	public List<CpmProfileRate> RateList { get; }

	public List<CpmProfileRateTier> RateTierList { get; }

	public CpmProfileRateComponentRevision()
	{
		RateStructList = new List<CpmProfileRateStruct>();
		RateStructTaxList = new List<CpmProfileRateStructTax>();
		RateStructChargeCategoryList = new List<CpmProfileRateStructChargeCategory>();
		RateStructHistoryList = new List<CpmProfileRateStructHistory>();
		RateHistoryList = new List<CpmProfileRateHistory>();
		ChargeCategoryApplicableTaxList = new List<CpmProfileChargeCategoryApplicableTax>();
		RateHistoryRateCollectionList = new List<CpmProfileRateHistoryRateCollection>();
		RateList = new List<CpmProfileRate>();
		RateTierList = new List<CpmProfileRateTier>();
	}
}
