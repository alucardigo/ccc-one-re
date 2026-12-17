using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
[XmlRoot(Namespace = "http://www.cccis.com/Pathways/Workfile", IsNullable = false)]
public class AEngine : Purchasable
{
	private long mileageField;

	private AEngineFuel fuelField;

	private bool fuelFieldSpecified;

	[DefaultValue(typeof(long), "0")]
	public long Mileage
	{
		get
		{
			return mileageField;
		}
		set
		{
			mileageField = value;
		}
	}

	public AEngineFuel Fuel
	{
		get
		{
			return fuelField;
		}
		set
		{
			fuelField = value;
		}
	}

	[XmlIgnore]
	public bool FuelSpecified
	{
		get
		{
			return fuelFieldSpecified;
		}
		set
		{
			fuelFieldSpecified = value;
		}
	}

	public AEngine()
	{
		mileageField = 0L;
	}
}
