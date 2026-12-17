namespace CCC.Touch.DomainObjects;

public sealed class RepairFacilityMessageTemplateSetting
{
	public int? Id { get; set; }

	public string Title { get; set; }

	public string Subject { get; set; }

	public string Content { get; set; }

	public RepairFacilityMessageTemplateType Type { get; set; }
}
