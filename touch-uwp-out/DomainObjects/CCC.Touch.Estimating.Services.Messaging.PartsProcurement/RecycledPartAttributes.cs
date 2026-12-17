using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class RecycledPartAttributes
{
	private string partGUIDField;

	private InterchangeDetailsType interchangeDetailsField;

	private Vehicle vehicleInfoField;

	private string partGradeField;

	private string partConditionField;

	private string damageCode1Field;

	private string damageCode2Field;

	private double? totalDamageHoursField;

	private bool totalDamageHoursFieldSpecified;

	private string assemblyIndicatorField;

	private string fitmentField;

	private decimal? coreChargeField;

	private bool coreChargeFieldSpecified;

	private long? partMileageField;

	private bool partMileageFieldSpecified;

	private string partYearField;

	private PartWarranty[] warrantyTypeField;

	private LocationTypeCode locationField;

	private bool locationFieldSpecified;

	private SideTypeCode sideField;

	private bool sideFieldSpecified;

	public string partGUID
	{
		get
		{
			return partGUIDField;
		}
		set
		{
			partGUIDField = value;
		}
	}

	public InterchangeDetailsType interchangeDetails
	{
		get
		{
			return interchangeDetailsField;
		}
		set
		{
			interchangeDetailsField = value;
		}
	}

	public Vehicle vehicleInfo
	{
		get
		{
			return vehicleInfoField;
		}
		set
		{
			vehicleInfoField = value;
		}
	}

	public string partGrade
	{
		get
		{
			return partGradeField;
		}
		set
		{
			partGradeField = value;
		}
	}

	public string partCondition
	{
		get
		{
			return partConditionField;
		}
		set
		{
			partConditionField = value;
		}
	}

	public string damageCode1
	{
		get
		{
			return damageCode1Field;
		}
		set
		{
			damageCode1Field = value;
		}
	}

	public string damageCode2
	{
		get
		{
			return damageCode2Field;
		}
		set
		{
			damageCode2Field = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public double? totalDamageHours
	{
		get
		{
			return totalDamageHoursField;
		}
		set
		{
			totalDamageHoursField = value;
		}
	}

	[XmlIgnore]
	public bool totalDamageHoursSpecified
	{
		get
		{
			return totalDamageHoursFieldSpecified;
		}
		set
		{
			totalDamageHoursFieldSpecified = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public string assemblyIndicator
	{
		get
		{
			return assemblyIndicatorField;
		}
		set
		{
			assemblyIndicatorField = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public string fitment
	{
		get
		{
			return fitmentField;
		}
		set
		{
			fitmentField = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public decimal? coreCharge
	{
		get
		{
			return coreChargeField;
		}
		set
		{
			coreChargeField = value;
		}
	}

	[XmlIgnore]
	public bool coreChargeSpecified
	{
		get
		{
			return coreChargeFieldSpecified;
		}
		set
		{
			coreChargeFieldSpecified = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public long? partMileage
	{
		get
		{
			return partMileageField;
		}
		set
		{
			partMileageField = value;
		}
	}

	[XmlIgnore]
	public bool partMileageSpecified
	{
		get
		{
			return partMileageFieldSpecified;
		}
		set
		{
			partMileageFieldSpecified = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public string partYear
	{
		get
		{
			return partYearField;
		}
		set
		{
			partYearField = value;
		}
	}

	[XmlElement("warrantyType")]
	public PartWarranty[] warrantyType
	{
		get
		{
			return warrantyTypeField;
		}
		set
		{
			warrantyTypeField = value;
		}
	}

	public LocationTypeCode location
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
	public bool locationSpecified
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

	public SideTypeCode side
	{
		get
		{
			return sideField;
		}
		set
		{
			sideField = value;
		}
	}

	[XmlIgnore]
	public bool sideSpecified
	{
		get
		{
			return sideFieldSpecified;
		}
		set
		{
			sideFieldSpecified = value;
		}
	}
}
