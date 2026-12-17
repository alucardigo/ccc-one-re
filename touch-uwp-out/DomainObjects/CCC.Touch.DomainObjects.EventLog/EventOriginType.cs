using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.EventLog;

public enum EventOriginType
{
	[XmlEnumSerialization("NONE")]
	None,
	[XmlEnumSerialization("REPAIR_FACILITY")]
	RepairFacility,
	[XmlEnumSerialization("INSURANCE_COMPANY")]
	InsuranceCompany,
	[XmlEnumSerialization("EVORG_CLAIM_OFFICE")]
	ClaimOffice,
	[XmlEnumSerialization("INDAPPR_COMPANY")]
	IndependentAppraiserCompany,
	[XmlEnumSerialization("INDAPPR_OFFICE")]
	IndependentAppraiserOffice
}
