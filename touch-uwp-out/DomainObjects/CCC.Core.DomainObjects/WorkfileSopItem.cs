using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.Serialization;

namespace CCC.Core.DomainObjects;

[DataContract]
public sealed class WorkfileSopItem
{
	[DataMember(Name = "id")]
	public long Id { get; set; }

	[DataMember(Name = "t")]
	public SopItemType Type { get; set; }

	[DataMember(Name = "s")]
	public SopItemStatus Status { get; set; }

	[DataMember(Name = "q")]
	public int Sequence { get; set; }

	[DataMember(Name = "n")]
	public string Name { get; set; }

	[DataMember(Name = "d")]
	public string Description { get; set; }

	[DataMember(Name = "tu")]
	public string TrainingUrl { get; set; }

	[DataMember(Name = "r")]
	public int? RequiredRoleId { get; set; }

	[DataMember(Name = "ic")]
	public DateTime CreatedDateTime { get; set; }

	[DataMember(Name = "hi")]
	public List<WorkfileSopItemHistory> HistoryItems { get; set; }

	[DataMember(Name = "im")]
	public bool IsMandatory { get; set; }

	public WorkfileSopItem()
	{
		HistoryItems = new List<WorkfileSopItemHistory>();
	}

	public WorkfileSopItemHistory GetLatestPositiveItem()
	{
		return HistoryItems.OrderByDescending((WorkfileSopItemHistory x) => x.CreatedDateTime).FirstOrDefault((WorkfileSopItemHistory y) => y.SopItemStatus == SopItemStatus.Positive);
	}

	public WorkfileSopItemHistory GetLatestNegativeItem()
	{
		return HistoryItems.OrderByDescending((WorkfileSopItemHistory x) => x.CreatedDateTime).FirstOrDefault((WorkfileSopItemHistory y) => y.SopItemStatus == SopItemStatus.Negative);
	}

	public bool NoteExists()
	{
		return HistoryItems.Any((WorkfileSopItemHistory x) => !string.IsNullOrEmpty(x.Notes));
	}

	public bool ImageExists()
	{
		return HistoryItems.Any((WorkfileSopItemHistory x) => x.IsPhoto);
	}

	public bool SignatureExists()
	{
		return HistoryItems.Any((WorkfileSopItemHistory x) => x.HasSignature);
	}
}
