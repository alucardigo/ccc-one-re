using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.648")]
[DebuggerStepThrough]
[XmlType("ClaimDescriptor", Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
public class ClaimDescriptorType
{
	private string claimReferenceIDField;

	private string[] aliasClaimReferenceIDsField;

	private string lossTypeCodeField;

	private string claimTypeCodeField;

	private long claimFolderIDField;

	private bool claimFolderIDFieldSpecified;

	private string clientFileIDField;

	private InsuranceCompanyType insuranceCompanyField;

	private ClaimOfficeType claimOfficeField;

	private AssignmentType assignmentDescriptorField;

	private RepairDetails assigneeDescriptorField;

	[XmlElement(Order = 0)]
	public string ClaimReferenceID
	{
		get
		{
			return claimReferenceIDField;
		}
		set
		{
			claimReferenceIDField = value;
		}
	}

	[XmlArray(Order = 1)]
	[XmlArrayItem("ClaimReferenceID", IsNullable = false)]
	public string[] AliasClaimReferenceIDs
	{
		get
		{
			return aliasClaimReferenceIDsField;
		}
		set
		{
			aliasClaimReferenceIDsField = value;
		}
	}

	[XmlElement(Order = 2)]
	public string LossTypeCode
	{
		get
		{
			return lossTypeCodeField;
		}
		set
		{
			lossTypeCodeField = value;
		}
	}

	[XmlElement(Order = 3)]
	public string ClaimTypeCode
	{
		get
		{
			return claimTypeCodeField;
		}
		set
		{
			claimTypeCodeField = value;
		}
	}

	[XmlElement(Order = 4)]
	public long ClaimFolderID
	{
		get
		{
			return claimFolderIDField;
		}
		set
		{
			claimFolderIDField = value;
		}
	}

	[XmlIgnore]
	public bool ClaimFolderIDSpecified
	{
		get
		{
			return claimFolderIDFieldSpecified;
		}
		set
		{
			claimFolderIDFieldSpecified = value;
		}
	}

	[XmlElement(Order = 5)]
	public string ClientFileID
	{
		get
		{
			return clientFileIDField;
		}
		set
		{
			clientFileIDField = value;
		}
	}

	[XmlElement(Order = 6)]
	public InsuranceCompanyType InsuranceCompany
	{
		get
		{
			return insuranceCompanyField;
		}
		set
		{
			insuranceCompanyField = value;
		}
	}

	[XmlElement(Order = 7)]
	public ClaimOfficeType ClaimOffice
	{
		get
		{
			return claimOfficeField;
		}
		set
		{
			claimOfficeField = value;
		}
	}

	[XmlElement(Order = 8)]
	public AssignmentType AssignmentDescriptor
	{
		get
		{
			return assignmentDescriptorField;
		}
		set
		{
			assignmentDescriptorField = value;
		}
	}

	[XmlElement(Order = 9)]
	public RepairDetails AssigneeDescriptor
	{
		get
		{
			return assigneeDescriptorField;
		}
		set
		{
			assigneeDescriptorField = value;
		}
	}
}
