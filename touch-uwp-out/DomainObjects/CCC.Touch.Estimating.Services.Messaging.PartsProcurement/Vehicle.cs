using System;
using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class Vehicle
{
	private string vinField;

	private bool vinDecodeFlagField;

	private bool vinDecodeFlagFieldSpecified;

	private string motorChapterIdField;

	private string motorSubIdField;

	private string standardVehicleSetField;

	private string vehicleOptionsMapCodeField;

	private string vehicleTypeField;

	private int yearField;

	private bool yearFieldSpecified;

	private string makeField;

	private string makeCodeField;

	private string modelField;

	private string modelCodeField;

	private string modelNumberField;

	private string vehicleEngineCodeField;

	private string vehicleEngineDescField;

	private long odometerReadingField;

	private bool odometerReadingFieldSpecified;

	private DateTime vehicleProductionDateField;

	private bool vehicleProductionDateFieldSpecified;

	private string bodyStyleCodeField;

	private string bodyStyleField;

	private string drivableField;

	private string primaryImpactField;

	private string secondaryImpactField;

	private string licensePlateNumField;

	private string licensePlateStateField;

	private string licensePlateTypeField;

	private string paintCodeField;

	private string trimCodeField;

	private string cccVehicleIdField;

	public string vin
	{
		get
		{
			return vinField;
		}
		set
		{
			vinField = value;
		}
	}

	public bool vinDecodeFlag
	{
		get
		{
			return vinDecodeFlagField;
		}
		set
		{
			vinDecodeFlagField = value;
		}
	}

	[XmlIgnore]
	public bool vinDecodeFlagSpecified
	{
		get
		{
			return vinDecodeFlagFieldSpecified;
		}
		set
		{
			vinDecodeFlagFieldSpecified = value;
		}
	}

	public string motorChapterId
	{
		get
		{
			return motorChapterIdField;
		}
		set
		{
			motorChapterIdField = value;
		}
	}

	public string motorSubId
	{
		get
		{
			return motorSubIdField;
		}
		set
		{
			motorSubIdField = value;
		}
	}

	public string standardVehicleSet
	{
		get
		{
			return standardVehicleSetField;
		}
		set
		{
			standardVehicleSetField = value;
		}
	}

	public string vehicleOptionsMapCode
	{
		get
		{
			return vehicleOptionsMapCodeField;
		}
		set
		{
			vehicleOptionsMapCodeField = value;
		}
	}

	public string vehicleType
	{
		get
		{
			return vehicleTypeField;
		}
		set
		{
			vehicleTypeField = value;
		}
	}

	public int year
	{
		get
		{
			return yearField;
		}
		set
		{
			yearField = value;
		}
	}

	[XmlIgnore]
	public bool yearSpecified
	{
		get
		{
			return yearFieldSpecified;
		}
		set
		{
			yearFieldSpecified = value;
		}
	}

	public string make
	{
		get
		{
			return makeField;
		}
		set
		{
			makeField = value;
		}
	}

	public string makeCode
	{
		get
		{
			return makeCodeField;
		}
		set
		{
			makeCodeField = value;
		}
	}

	public string model
	{
		get
		{
			return modelField;
		}
		set
		{
			modelField = value;
		}
	}

	public string modelCode
	{
		get
		{
			return modelCodeField;
		}
		set
		{
			modelCodeField = value;
		}
	}

	public string modelNumber
	{
		get
		{
			return modelNumberField;
		}
		set
		{
			modelNumberField = value;
		}
	}

	public string vehicleEngineCode
	{
		get
		{
			return vehicleEngineCodeField;
		}
		set
		{
			vehicleEngineCodeField = value;
		}
	}

	public string vehicleEngineDesc
	{
		get
		{
			return vehicleEngineDescField;
		}
		set
		{
			vehicleEngineDescField = value;
		}
	}

	public long odometerReading
	{
		get
		{
			return odometerReadingField;
		}
		set
		{
			odometerReadingField = value;
		}
	}

	[XmlIgnore]
	public bool odometerReadingSpecified
	{
		get
		{
			return odometerReadingFieldSpecified;
		}
		set
		{
			odometerReadingFieldSpecified = value;
		}
	}

	[XmlElement(DataType = "date")]
	public DateTime vehicleProductionDate
	{
		get
		{
			return vehicleProductionDateField;
		}
		set
		{
			vehicleProductionDateField = value;
		}
	}

	[XmlIgnore]
	public bool vehicleProductionDateSpecified
	{
		get
		{
			return vehicleProductionDateFieldSpecified;
		}
		set
		{
			vehicleProductionDateFieldSpecified = value;
		}
	}

	public string bodyStyleCode
	{
		get
		{
			return bodyStyleCodeField;
		}
		set
		{
			bodyStyleCodeField = value;
		}
	}

	public string bodyStyle
	{
		get
		{
			return bodyStyleField;
		}
		set
		{
			bodyStyleField = value;
		}
	}

	public string drivable
	{
		get
		{
			return drivableField;
		}
		set
		{
			drivableField = value;
		}
	}

	public string primaryImpact
	{
		get
		{
			return primaryImpactField;
		}
		set
		{
			primaryImpactField = value;
		}
	}

	public string secondaryImpact
	{
		get
		{
			return secondaryImpactField;
		}
		set
		{
			secondaryImpactField = value;
		}
	}

	public string licensePlateNum
	{
		get
		{
			return licensePlateNumField;
		}
		set
		{
			licensePlateNumField = value;
		}
	}

	public string licensePlateState
	{
		get
		{
			return licensePlateStateField;
		}
		set
		{
			licensePlateStateField = value;
		}
	}

	public string licensePlateType
	{
		get
		{
			return licensePlateTypeField;
		}
		set
		{
			licensePlateTypeField = value;
		}
	}

	public string paintCode
	{
		get
		{
			return paintCodeField;
		}
		set
		{
			paintCodeField = value;
		}
	}

	public string trimCode
	{
		get
		{
			return trimCodeField;
		}
		set
		{
			trimCodeField = value;
		}
	}

	public string cccVehicleId
	{
		get
		{
			return cccVehicleIdField;
		}
		set
		{
			cccVehicleIdField = value;
		}
	}
}
