using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

public enum EstimateRuleSourceType
{
	[Display(Name = "Unknown")]
	[XmlEnumSerialization("SOURCE_UNKNOWN")]
	Unknown,
	[Display(Name = "Claim Office")]
	[XmlEnumSerialization("FROM_CLAIMOFFICE")]
	ClaimOffice,
	[Display(Name = "Repair Facility")]
	[XmlEnumSerialization("FROM_REPAIRFACILITY")]
	RepairFacility,
	[Display(Name = "Independant Appraiser")]
	[XmlEnumSerialization("FROM_IAOFFICE")]
	IaOffice,
	[Display(Name = "Contract Customer")]
	[XmlEnumSerialization("FROM_CONTRACTCUSTOMER")]
	ContractCustomer
}
