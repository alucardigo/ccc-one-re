using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "4.0.30319.1")]
[DebuggerStepThrough]
[XmlType("Assignment", Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
public class AssignmentType
{
	private string[] deliveryMethodListField;

	private string appraiserAssignmentStatusField;

	private string assignmentMaintenanceCodeField;

	private string assigningCompanyTypeCodeField;

	private string insuranceAssignmentStatusField;

	[XmlArray(Order = 0)]
	[XmlArrayItem("DeliveryMethod", IsNullable = false)]
	public string[] DeliveryMethodList
	{
		get
		{
			return deliveryMethodListField;
		}
		set
		{
			deliveryMethodListField = value;
		}
	}

	[XmlElement(Order = 1)]
	public string AppraiserAssignmentStatus
	{
		get
		{
			return appraiserAssignmentStatusField;
		}
		set
		{
			appraiserAssignmentStatusField = value;
		}
	}

	[XmlElement(Order = 2)]
	public string AssignmentMaintenanceCode
	{
		get
		{
			return assignmentMaintenanceCodeField;
		}
		set
		{
			assignmentMaintenanceCodeField = value;
		}
	}

	[XmlElement(Order = 3)]
	public string AssigningCompanyTypeCode
	{
		get
		{
			return assigningCompanyTypeCodeField;
		}
		set
		{
			assigningCompanyTypeCodeField = value;
		}
	}

	[XmlElement(Order = 4)]
	public string InsuranceAssignmentStatus
	{
		get
		{
			return insuranceAssignmentStatusField;
		}
		set
		{
			insuranceAssignmentStatusField = value;
		}
	}
}
