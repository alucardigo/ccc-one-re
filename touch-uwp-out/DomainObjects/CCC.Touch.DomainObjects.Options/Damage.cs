using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
public class Damage
{
	private ImpactCodeType impactCodeTypeField;

	private short priDamageCodeField;

	private string priDamageDescField;

	private short secDamageCodeField;

	private string secDamageDescField;

	private DamageDriveable driveableField;

	private string priorNoteTextField;

	private string impactNoteField;

	private string damagedVehicleLocationField;

	private double damageAmountField;

	private bool damageEstIndicatorField;

	private bool damageIndicatorField;

	private bool damageDefaultFlagField;

	private VehAdDamageManagerVehAdDamage[] addDamageManagerField;

	[DefaultValue(ImpactCodeType.CE)]
	public ImpactCodeType ImpactCodeType
	{
		get
		{
			return impactCodeTypeField;
		}
		set
		{
			impactCodeTypeField = value;
		}
	}

	[DefaultValue(typeof(short), "0")]
	public short PriDamageCode
	{
		get
		{
			return priDamageCodeField;
		}
		set
		{
			priDamageCodeField = value;
		}
	}

	public string PriDamageDesc
	{
		get
		{
			return priDamageDescField;
		}
		set
		{
			priDamageDescField = value;
		}
	}

	[DefaultValue(typeof(short), "0")]
	public short SecDamageCode
	{
		get
		{
			return secDamageCodeField;
		}
		set
		{
			secDamageCodeField = value;
		}
	}

	public string SecDamageDesc
	{
		get
		{
			return secDamageDescField;
		}
		set
		{
			secDamageDescField = value;
		}
	}

	[DefaultValue(DamageDriveable.UNKNOWN)]
	public DamageDriveable Driveable
	{
		get
		{
			return driveableField;
		}
		set
		{
			driveableField = value;
		}
	}

	public string PriorNoteText
	{
		get
		{
			return priorNoteTextField;
		}
		set
		{
			priorNoteTextField = value;
		}
	}

	public string ImpactNote
	{
		get
		{
			return impactNoteField;
		}
		set
		{
			impactNoteField = value;
		}
	}

	public string DamagedVehicleLocation
	{
		get
		{
			return damagedVehicleLocationField;
		}
		set
		{
			damagedVehicleLocationField = value;
		}
	}

	[DefaultValue(0)]
	public double DamageAmount
	{
		get
		{
			return damageAmountField;
		}
		set
		{
			damageAmountField = value;
		}
	}

	[DefaultValue(false)]
	public bool DamageEstIndicator
	{
		get
		{
			return damageEstIndicatorField;
		}
		set
		{
			damageEstIndicatorField = value;
		}
	}

	[DefaultValue(false)]
	public bool DamageIndicator
	{
		get
		{
			return damageIndicatorField;
		}
		set
		{
			damageIndicatorField = value;
		}
	}

	[DefaultValue(false)]
	public bool DamageDefaultFlag
	{
		get
		{
			return damageDefaultFlagField;
		}
		set
		{
			damageDefaultFlagField = value;
		}
	}

	[XmlArrayItem("VehAdDamage", IsNullable = false)]
	public VehAdDamageManagerVehAdDamage[] AddDamageManager
	{
		get
		{
			return addDamageManagerField;
		}
		set
		{
			addDamageManagerField = value;
		}
	}

	public Damage()
	{
		impactCodeTypeField = ImpactCodeType.CE;
		priDamageCodeField = 0;
		secDamageCodeField = 0;
		driveableField = DamageDriveable.UNKNOWN;
		damageAmountField = 0.0;
		damageEstIndicatorField = false;
		damageIndicatorField = false;
		damageDefaultFlagField = false;
	}
}
