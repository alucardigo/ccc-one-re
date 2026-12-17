using System;
using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.6.1055.0")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class MfgRebateProgram
{
	private string programNameField;

	private string vehMakeCodeField;

	private int vehStartYearField;

	private bool vehStartYearFieldSpecified;

	private int vehEndYearField;

	private bool vehEndYearFieldSpecified;

	private string programDescriptionField;

	private DateTime startDateField;

	private bool startDateFieldSpecified;

	private DateTime endDateField;

	private bool endDateFieldSpecified;

	private RebateTypes rebateTypeField;

	private bool rebateTypeFieldSpecified;

	private double rebateField;

	private bool rebateFieldSpecified;

	public string programName
	{
		get
		{
			return programNameField;
		}
		set
		{
			programNameField = value;
		}
	}

	public string vehMakeCode
	{
		get
		{
			return vehMakeCodeField;
		}
		set
		{
			vehMakeCodeField = value;
		}
	}

	public int vehStartYear
	{
		get
		{
			return vehStartYearField;
		}
		set
		{
			vehStartYearField = value;
		}
	}

	[XmlIgnore]
	public bool vehStartYearSpecified
	{
		get
		{
			return vehStartYearFieldSpecified;
		}
		set
		{
			vehStartYearFieldSpecified = value;
		}
	}

	public int vehEndYear
	{
		get
		{
			return vehEndYearField;
		}
		set
		{
			vehEndYearField = value;
		}
	}

	[XmlIgnore]
	public bool vehEndYearSpecified
	{
		get
		{
			return vehEndYearFieldSpecified;
		}
		set
		{
			vehEndYearFieldSpecified = value;
		}
	}

	public string programDescription
	{
		get
		{
			return programDescriptionField;
		}
		set
		{
			programDescriptionField = value;
		}
	}

	[XmlElement(DataType = "date")]
	public DateTime startDate
	{
		get
		{
			return startDateField;
		}
		set
		{
			startDateField = value;
		}
	}

	[XmlIgnore]
	public bool startDateSpecified
	{
		get
		{
			return startDateFieldSpecified;
		}
		set
		{
			startDateFieldSpecified = value;
		}
	}

	[XmlElement(DataType = "date")]
	public DateTime endDate
	{
		get
		{
			return endDateField;
		}
		set
		{
			endDateField = value;
		}
	}

	[XmlIgnore]
	public bool endDateSpecified
	{
		get
		{
			return endDateFieldSpecified;
		}
		set
		{
			endDateFieldSpecified = value;
		}
	}

	public RebateTypes rebateType
	{
		get
		{
			return rebateTypeField;
		}
		set
		{
			rebateTypeField = value;
		}
	}

	[XmlIgnore]
	public bool rebateTypeSpecified
	{
		get
		{
			return rebateTypeFieldSpecified;
		}
		set
		{
			rebateTypeFieldSpecified = value;
		}
	}

	public double rebate
	{
		get
		{
			return rebateField;
		}
		set
		{
			rebateField = value;
		}
	}

	[XmlIgnore]
	public bool rebateSpecified
	{
		get
		{
			return rebateFieldSpecified;
		}
		set
		{
			rebateFieldSpecified = value;
		}
	}
}
