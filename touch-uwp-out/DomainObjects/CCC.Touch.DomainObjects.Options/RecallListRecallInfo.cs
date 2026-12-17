using System;
using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(AnonymousType = true, Namespace = "http://www.cccis.com/Pathways/Workfile")]
public class RecallListRecallInfo
{
	private string nHTSAidField;

	private string recallTextField;

	private DateTime attachDateField;

	private bool attachDateFieldSpecified;

	private string notifyMonthField;

	private string notifyDayField;

	private string notifyYearField;

	private string numUnitsField;

	[DefaultValue("0")]
	public string NHTSAid
	{
		get
		{
			return nHTSAidField;
		}
		set
		{
			nHTSAidField = value;
		}
	}

	public string RecallText
	{
		get
		{
			return recallTextField;
		}
		set
		{
			recallTextField = value;
		}
	}

	[XmlElement(DataType = "date")]
	public DateTime AttachDate
	{
		get
		{
			return attachDateField;
		}
		set
		{
			attachDateField = value;
		}
	}

	[XmlIgnore]
	public bool AttachDateSpecified
	{
		get
		{
			return attachDateFieldSpecified;
		}
		set
		{
			attachDateFieldSpecified = value;
		}
	}

	public string NotifyMonth
	{
		get
		{
			return notifyMonthField;
		}
		set
		{
			notifyMonthField = value;
		}
	}

	public string NotifyDay
	{
		get
		{
			return notifyDayField;
		}
		set
		{
			notifyDayField = value;
		}
	}

	public string NotifyYear
	{
		get
		{
			return notifyYearField;
		}
		set
		{
			notifyYearField = value;
		}
	}

	public string NumUnits
	{
		get
		{
			return numUnitsField;
		}
		set
		{
			numUnitsField = value;
		}
	}

	public RecallListRecallInfo()
	{
		nHTSAidField = "0";
	}
}
