using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
public class Description
{
	private short yearField;

	private string fullMakeField;

	private int regionField;

	private bool regionFieldSpecified;

	private string makeField;

	private string modelField;

	private string modelCodeField;

	private string modelNumberField;

	private string engineField;

	private string engineCodeField;

	private string bodyStyleField;

	private string bodyStyleCodeField;

	private string vehicleTypeField;

	private long regionalValueField;

	private string cCCRefIDField;

	private string motorSubIDField;

	private string motorChapterIDField;

	private bool stdVehSetField;

	private bool vinDecodeErrorField;

	private string stdOptionsStringField;

	private string stdOptionsIDField;

	private RecallListRecallInfo[] recallListField;

	private string repairableVehCondField;

	private int chapterOriginField;

	private bool chapterOriginFieldSpecified;

	[DefaultValue(typeof(short), "0")]
	public short Year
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

	public string FullMake
	{
		get
		{
			return fullMakeField;
		}
		set
		{
			fullMakeField = value;
		}
	}

	public int Region
	{
		get
		{
			return regionField;
		}
		set
		{
			regionField = value;
		}
	}

	[XmlIgnore]
	public bool RegionSpecified
	{
		get
		{
			return regionFieldSpecified;
		}
		set
		{
			regionFieldSpecified = value;
		}
	}

	public string Make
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

	public string Model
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

	public string ModelCode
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

	public string ModelNumber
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

	public string Engine
	{
		get
		{
			return engineField;
		}
		set
		{
			engineField = value;
		}
	}

	public string EngineCode
	{
		get
		{
			return engineCodeField;
		}
		set
		{
			engineCodeField = value;
		}
	}

	public string BodyStyle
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

	public string BodyStyleCode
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

	public string VehicleType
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

	[DefaultValue(typeof(long), "0")]
	public long RegionalValue
	{
		get
		{
			return regionalValueField;
		}
		set
		{
			regionalValueField = value;
		}
	}

	public string CCCRefID
	{
		get
		{
			return cCCRefIDField;
		}
		set
		{
			cCCRefIDField = value;
		}
	}

	public string MotorSubID
	{
		get
		{
			return motorSubIDField;
		}
		set
		{
			motorSubIDField = value;
		}
	}

	public string MotorChapterID
	{
		get
		{
			return motorChapterIDField;
		}
		set
		{
			motorChapterIDField = value;
		}
	}

	[DefaultValue(false)]
	public bool StdVehSet
	{
		get
		{
			return stdVehSetField;
		}
		set
		{
			stdVehSetField = value;
		}
	}

	[DefaultValue(false)]
	public bool VinDecodeError
	{
		get
		{
			return vinDecodeErrorField;
		}
		set
		{
			vinDecodeErrorField = value;
		}
	}

	public string StdOptionsString
	{
		get
		{
			return stdOptionsStringField;
		}
		set
		{
			stdOptionsStringField = value;
		}
	}

	public string StdOptionsID
	{
		get
		{
			return stdOptionsIDField;
		}
		set
		{
			stdOptionsIDField = value;
		}
	}

	[XmlArrayItem("RecallInfo", IsNullable = false)]
	public RecallListRecallInfo[] RecallList
	{
		get
		{
			return recallListField;
		}
		set
		{
			recallListField = value;
		}
	}

	public string RepairableVehCond
	{
		get
		{
			return repairableVehCondField;
		}
		set
		{
			repairableVehCondField = value;
		}
	}

	public int ChapterOrigin
	{
		get
		{
			return chapterOriginField;
		}
		set
		{
			chapterOriginField = value;
		}
	}

	[XmlIgnore]
	public bool ChapterOriginSpecified
	{
		get
		{
			return chapterOriginFieldSpecified;
		}
		set
		{
			chapterOriginFieldSpecified = value;
		}
	}

	public Description()
	{
		yearField = 0;
		regionalValueField = 0L;
		stdVehSetField = false;
		vinDecodeErrorField = false;
	}
}
