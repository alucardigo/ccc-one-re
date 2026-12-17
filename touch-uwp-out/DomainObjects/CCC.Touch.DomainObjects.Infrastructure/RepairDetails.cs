using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.648")]
[DebuggerStepThrough]
[XmlType("RepairDetails", Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
public class RepairDetails
{
	private AppraiserType appraiserField;

	private IDType parentIDField;

	private AppraiserType previousAssigneeField;

	[XmlElement(Order = 0)]
	public AppraiserType Appraiser
	{
		get
		{
			return appraiserField;
		}
		set
		{
			appraiserField = value;
		}
	}

	[XmlElement(Order = 1)]
	public IDType ParentID
	{
		get
		{
			return parentIDField;
		}
		set
		{
			parentIDField = value;
		}
	}

	[XmlElement(Order = 2)]
	public AppraiserType PreviousAssignee
	{
		get
		{
			return previousAssigneeField;
		}
		set
		{
			previousAssigneeField = value;
		}
	}
}
