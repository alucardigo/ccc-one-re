using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
public class RefurbMgr
{
	private bool refurbSubmissionStatusField;

	private Refurb[] failedMandatoryListField;

	private Refurb[] refurbsListField;

	private Refurb[] refurbsSavedListField;

	[DefaultValue(false)]
	public bool RefurbSubmissionStatus
	{
		get
		{
			return refurbSubmissionStatusField;
		}
		set
		{
			refurbSubmissionStatusField = value;
		}
	}

	[XmlArrayItem(IsNullable = false)]
	public Refurb[] FailedMandatoryList
	{
		get
		{
			return failedMandatoryListField;
		}
		set
		{
			failedMandatoryListField = value;
		}
	}

	[XmlArrayItem(IsNullable = false)]
	public Refurb[] RefurbsList
	{
		get
		{
			return refurbsListField;
		}
		set
		{
			refurbsListField = value;
		}
	}

	[XmlArrayItem(IsNullable = false)]
	public Refurb[] RefurbsSavedList
	{
		get
		{
			return refurbsSavedListField;
		}
		set
		{
			refurbsSavedListField = value;
		}
	}

	public RefurbMgr()
	{
		refurbSubmissionStatusField = false;
	}
}
