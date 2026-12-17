using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(AnonymousType = true, Namespace = "http://www.cccis.com/Pathways/Workfile")]
[XmlRoot(Namespace = "http://www.cccis.com/Pathways/Workfile", IsNullable = false)]
public class ECAs
{
	private string codeField;

	private short eCARatingField;

	private ECAsRatingSource ratingSourceField;

	private bool ratingSourceFieldSpecified;

	private string noteField;

	public string Code
	{
		get
		{
			return codeField;
		}
		set
		{
			codeField = value;
		}
	}

	[DefaultValue(typeof(short), "-1")]
	public short ECARating
	{
		get
		{
			return eCARatingField;
		}
		set
		{
			eCARatingField = value;
		}
	}

	public ECAsRatingSource RatingSource
	{
		get
		{
			return ratingSourceField;
		}
		set
		{
			ratingSourceField = value;
		}
	}

	[XmlIgnore]
	public bool RatingSourceSpecified
	{
		get
		{
			return ratingSourceFieldSpecified;
		}
		set
		{
			ratingSourceFieldSpecified = value;
		}
	}

	public string Note
	{
		get
		{
			return noteField;
		}
		set
		{
			noteField = value;
		}
	}

	public ECAs()
	{
		eCARatingField = -1;
	}
}
