namespace CCC.Touch.DomainObjects.Rates;

public class RateChargeCategory
{
	private string _name;

	public string Abbreviation { get; set; }

	public bool ApplyCountyTax { get; set; }

	public bool ApplyMunicipalTax { get; set; }

	public bool ApplyOtherTax1 { get; set; }

	public bool ApplyOtherTax2 { get; set; }

	public bool ApplySalesTax { get; set; }

	public bool ApplyTotalLossTax { get; set; }

	public decimal Discount { get; set; }

	public bool IsPermanent { get; set; }

	public decimal Markup { get; set; }

	public string Name
	{
		get
		{
			if (SubType == ChargeCategorySubType.LbrUser1 || SubType == ChargeCategorySubType.LbrUser2 || SubType == ChargeCategorySubType.LbrUser3 || SubType == ChargeCategorySubType.LbrUser4 || SubType == ChargeCategorySubType.MiscUser1 || SubType == ChargeCategorySubType.MiscUser2 || SubType == ChargeCategorySubType.MiscUser3 || SubType == ChargeCategorySubType.MiscUser4)
			{
				return _name;
			}
			return string.Empty;
		}
		set
		{
			_name = value;
		}
	}

	public decimal Rate { get; set; }

	public ChargeCategorySubType SubType { get; set; }

	public ChargeCategoryType Type { get; set; }
}
