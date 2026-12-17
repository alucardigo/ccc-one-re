namespace CCC.Touch.DomainObjects.Attachments;

public class ImageComp
{
	public string ImageNote1 { get; set; }

	public string ImageNote2 { get; set; }

	public ImageCollection Images { get; set; }

	public ImageComp()
	{
		Images = new ImageCollection();
	}
}
