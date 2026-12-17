using CCC.Touch.DomainObjects.Attachments;

namespace CCC.Core.DomainObjects.Messaging;

public sealed class UpdateSopItemRequest
{
	public long WorkfileSopItemId { get; set; }

	public long WorkfileId { get; set; }

	public long? CustomerVisitId { get; set; }

	public SopItemType Type { get; set; }

	public SopItemStatus? Status { get; set; }

	public SopWarningLightType? WarningLightsBefore { get; set; }

	public SopWarningLightType? WarningLightsAfter { get; set; }

	public int? UpdDocumentId { get; set; }

	public string UpdDocument { get; set; }

	public string Notes { get; set; }

	public WorkfileAttachment Attachment { get; set; }
}
