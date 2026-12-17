using System;
using System.Runtime.Serialization;

namespace CCC.Core.DomainObjects;

[DataContract]
public sealed class WorkfileSopItemHistory
{
	[DataMember(Name = "id")]
	public long Id { get; set; }

	[DataMember(Name = "ii")]
	public long WorkfileSopItemId { get; set; }

	[DataMember(Name = "s")]
	public SopItemStatus SopItemStatus { get; set; }

	[DataMember(Name = "cu")]
	public int CreatedByUserId { get; set; }

	[DataMember(Name = "cd")]
	public string CreatedByDisplayName { get; set; }

	[DataMember(Name = "n")]
	public string Notes { get; set; }

	[DataMember(Name = "ag")]
	public Guid? AttachmentGuid { get; set; }

	[DataMember(Name = "ip")]
	public bool IsPhoto { get; set; }

	[DataMember(Name = "is")]
	public bool HasSignature { get; set; }

	[DataMember(Name = "d")]
	public DateTime CreatedDateTime { get; set; }

	[DataMember(Name = "e")]
	public string AttachmentExtension { get; set; }
}
