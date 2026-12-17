using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Contacts;

public static class ContactTypeSingletons
{
	private static List<ContactType> Types = new List<ContactType>
	{
		ContactType.VehicleOwner,
		ContactType.Adjuster,
		ContactType.VehicleDriver,
		ContactType.Insured
	};

	public static bool IsSingleton(ContactType contactType)
	{
		return Types.Contains(contactType);
	}
}
