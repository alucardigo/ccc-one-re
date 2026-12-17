using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class ImageURLType
{
	private string imageURLField;

	private ImageTypeCode imageTypeField;

	private bool imageTypeFieldSpecified;

	private string imageLengthField;

	private string imageWidthField;

	private string imageLinkIdField;

	public string imageURL
	{
		get
		{
			return imageURLField;
		}
		set
		{
			imageURLField = value;
		}
	}

	public ImageTypeCode imageType
	{
		get
		{
			return imageTypeField;
		}
		set
		{
			imageTypeField = value;
		}
	}

	[XmlIgnore]
	public bool imageTypeSpecified
	{
		get
		{
			return imageTypeFieldSpecified;
		}
		set
		{
			imageTypeFieldSpecified = value;
		}
	}

	[XmlElement(DataType = "integer")]
	public string imageLength
	{
		get
		{
			return imageLengthField;
		}
		set
		{
			imageLengthField = value;
		}
	}

	[XmlElement(DataType = "integer")]
	public string imageWidth
	{
		get
		{
			return imageWidthField;
		}
		set
		{
			imageWidthField = value;
		}
	}

	[XmlElement(DataType = "integer")]
	public string imageLinkId
	{
		get
		{
			return imageLinkIdField;
		}
		set
		{
			imageLinkIdField = value;
		}
	}
}
