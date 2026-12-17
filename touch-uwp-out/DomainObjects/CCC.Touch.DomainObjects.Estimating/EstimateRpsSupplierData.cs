using System;
using CCC.Touch.DomainObjects.Profiles;

namespace CCC.Touch.DomainObjects.Estimating;

public class EstimateRpsSupplierData
{
	public RpsSuppliersProfileComponent SupplierData { get; set; }

	public string RpsDataFileName { get; set; }

	public string RpsDataDir { get; set; }

	public string RpsHeaderFile { get; set; }

	public string CompanyCode { get; set; }

	public string ClaimReference { get; set; }

	public string ControlNumber { get; set; }

	public string DistinctPartCodes { get; set; }

	public string ReturnCode { get; set; }

	public DateTime? CreationDate { get; set; }

	public int? PriceType { get; set; }

	public string PriceExists { get; set; }

	public string RequestReferenceID { get; set; }

	public EstimateRpsSupplierData()
	{
		SupplierData = new RpsSuppliersProfileComponent();
	}
}
