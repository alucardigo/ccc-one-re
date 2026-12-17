using System;

namespace CCC.Touch.DomainObjects.Quote;

public interface IVendorQuoteItemRebateAttributes
{
	string RebateProgramName { get; set; }

	string RebateVehicleMakeCodes { get; set; }

	int? RebateVehicleStartYear { get; set; }

	int? RebateVehicleEndYear { get; set; }

	string RebateProgramDescription { get; set; }

	DateTime? RebateStartDate { get; set; }

	DateTime? RebateEndDate { get; set; }

	VendorQuoteItemRebateType? RebateType { get; set; }

	decimal? Rebate { get; set; }
}
