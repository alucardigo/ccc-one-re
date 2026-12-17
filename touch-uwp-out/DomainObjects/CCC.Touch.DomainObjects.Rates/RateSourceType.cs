using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rates;

public enum RateSourceType
{
	[XmlEnumSerialization("SOURCE_UNKNOWN")]
	Unknown,
	[XmlEnumSerialization("FROM_CLAIMOFFICE")]
	ClaimOffice,
	[XmlEnumSerialization("FROM_REPAIRFACILITY")]
	RepairFacility,
	[XmlEnumSerialization("FROM_IAOFFICE")]
	IAOffice,
	[XmlEnumSerialization("FROM_CONTRACTCUSTOMER")]
	ContractCustomer
}
