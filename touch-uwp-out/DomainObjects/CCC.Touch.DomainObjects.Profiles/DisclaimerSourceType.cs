using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Profiles;

public enum DisclaimerSourceType
{
	[XmlEnumSerialization("OWNER")]
	VehicleOwnerState,
	[XmlEnumSerialization("RPRFACILITY")]
	RepairFacilityState,
	[XmlEnumSerialization("BRANCHOFFICE")]
	InsuranceCompanyState
}
