namespace CCC.Touch.DomainObjects.RepairFacility;

public sealed class RepairFacilitySignatureTemplate
{
	public int? TemplateId { get; set; }

	public int RepairFacilityId { get; set; }

	public byte SortOrder { get; set; }

	public string Title { get; set; }

	public string BodyText { get; set; }
}
