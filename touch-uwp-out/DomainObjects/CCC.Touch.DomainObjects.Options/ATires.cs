using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
[XmlRoot(Namespace = "http://www.cccis.com/Pathways/Workfile", IsNullable = false)]
public class ATires : Purchasable
{
	private short numTiresField;

	private ATiresTireWear tireWearField;

	private bool tireWearFieldSpecified;

	[DefaultValue(typeof(short), "0")]
	public short NumTires
	{
		get
		{
			return numTiresField;
		}
		set
		{
			numTiresField = value;
		}
	}

	public ATiresTireWear TireWear
	{
		get
		{
			return tireWearField;
		}
		set
		{
			tireWearField = value;
		}
	}

	[XmlIgnore]
	public bool TireWearSpecified
	{
		get
		{
			return tireWearFieldSpecified;
		}
		set
		{
			tireWearFieldSpecified = value;
		}
	}

	public ATires()
	{
		numTiresField = 0;
	}
}
