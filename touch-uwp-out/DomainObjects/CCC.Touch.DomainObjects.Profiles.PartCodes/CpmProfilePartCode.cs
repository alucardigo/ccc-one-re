namespace CCC.Touch.DomainObjects.Profiles.PartCodes;

public class CpmProfilePartCode
{
	public string PartCode { get; set; }

	public string Description { get; set; }

	public byte PartTypeId { get; set; }

	public byte OperationTypeId { get; set; }

	public decimal? Price { get; set; }

	public int? Quantity { get; set; }

	public decimal? PaintHours { get; set; }

	public decimal? LaborHours { get; set; }

	public byte? LaborChargeCategorySubtypeId { get; set; }

	public byte? PartChargeCategorySubtypeId { get; set; }

	public string LinkCode { get; set; }

	public string CccPartType { get; set; }

	public string ClaimTypes { get; set; }

	public string Group { get; set; }

	public byte? TableOriginTypeId { get; set; }
}
