using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(AnonymousType = true, Namespace = "http://www.cccis.com/Pathways/Workfile")]
public class VehTireManagerVehTire
{
	private VehTireManagerVehTireLocation locationField;

	private bool locationFieldSpecified;

	private string mfgField;

	private string sizeField;

	private string typeField;

	private string treadField;

	public VehTireManagerVehTireLocation Location
	{
		get
		{
			return locationField;
		}
		set
		{
			locationField = value;
		}
	}

	[XmlIgnore]
	public bool LocationSpecified
	{
		get
		{
			return locationFieldSpecified;
		}
		set
		{
			locationFieldSpecified = value;
		}
	}

	public string Mfg
	{
		get
		{
			return mfgField;
		}
		set
		{
			mfgField = value;
		}
	}

	public string Size
	{
		get
		{
			return sizeField;
		}
		set
		{
			sizeField = value;
		}
	}

	public string Type
	{
		get
		{
			return typeField;
		}
		set
		{
			typeField = value;
		}
	}

	public string Tread
	{
		get
		{
			return treadField;
		}
		set
		{
			treadField = value;
		}
	}
}
