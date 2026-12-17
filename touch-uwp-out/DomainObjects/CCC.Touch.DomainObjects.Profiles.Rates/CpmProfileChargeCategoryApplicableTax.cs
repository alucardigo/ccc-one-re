namespace CCC.Touch.DomainObjects.Profiles.Rates;

public class CpmProfileChargeCategoryApplicableTax
{
	public int ChargeCategoryApplicableTaxId { get; set; }

	public bool? SalesTax { get; set; }

	public bool? TotalLossTax { get; set; }

	public bool? MunicipalTax { get; set; }

	public bool? CountyTax { get; set; }

	public bool? Other1Tax { get; set; }

	public bool? Other2Tax { get; set; }
}
