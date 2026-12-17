using System;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Attachments;

public sealed class WorkfileAttachment
{
	private string _notes;

	private string _description;

	private string _extension;

	private string _estimateVersion;

	public bool SendToInsurance { get; set; }

	public Guid Guid { get; set; }

	public bool IsPhoto { get; set; }

	public bool HasThumbnail { get; set; }

	public string OriginalFileName { get; set; }

	public string InternalAttachmentTypeCode { get; set; }

	public string Extension
	{
		get
		{
			return _extension;
		}
		set
		{
			string extension = value.SafeTrim();
			_extension = extension;
		}
	}

	public long? InvoiceID { get; set; }

	public long? CreditMemoID { get; set; }

	public long? CustomerPaymentID { get; set; }

	public bool IsThumbnailFound { get; set; }

	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("Description", text, 0, 100, isNullValid: true);
			_description = text;
		}
	}

	public string Notes
	{
		get
		{
			return _notes;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("Notes", text, 0, 1000, isNullValid: true);
			_notes = text;
		}
	}

	public bool? IsPrimary { get; set; }

	public string EstimateVersion
	{
		get
		{
			return _estimateVersion;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("EstimateVersion", text, 0, 3, isNullValid: true);
			_estimateVersion = text;
		}
	}

	public AttachmentClassification? Classification { get; set; }

	public short? AttachmentSizeKB { get; set; }

	public DateTime? CreateDate { get; set; }

	public bool IsEditable { get; set; }

	public bool IsDeletable { get; set; }

	public bool IsPublic { get; set; }

	public bool IsSentExternally { get; set; }

	public string RepairPhaseName { get; set; }

	public bool IsPdfDocument => string.Compare(Extension, "pdf", StringComparison.OrdinalIgnoreCase) == 0;

	public short? DisplayIndex { get; set; }

	public bool ImageIsLoaded { get; set; }

	public bool IsExternalSendNecessary { get; set; }

	public bool? HasSignature { get; set; }

	public WorkfileAttachment()
	{
		Guid = Guid.Empty;
	}
}
