using CCC.Touch.DomainObjects.Parts;

namespace CCC.Touch.DomainObjects.Quote;

public interface IVendorQuoteItemAroAttributes : IPartDesignation
{
	string PartNumber { get; set; }

	string WarrantyType { get; set; }

	string AssemblyIndicator { get; set; }

	string Fitment { get; set; }

	new string Brands { get; set; }

	new string IndustryCertifications { get; set; }

	new string SupplierDesignations { get; set; }

	new string InsurancePrograms { get; set; }

	int? ReconditionedMethodology { get; set; }

	decimal? CoreCharge { get; set; }
}
