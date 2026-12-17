using System;

namespace CCC.Touch.DomainObjects.Attachments;

public class Image
{
	public string Description { get; set; }

	public int? EstimateId { get; set; }

	public string ImageReference { get; set; }

	public int ImageSize { get; set; }

	public DateTime? CreateDate { get; set; }

	public string FileType { get; set; }

	public string FileExtension { get; set; }

	public DateTime? CaptureTimeUtc { get; set; }

	public decimal? Latitude { get; set; }

	public decimal? Longitude { get; set; }

	public byte? ClassificationId { get; set; }
}
