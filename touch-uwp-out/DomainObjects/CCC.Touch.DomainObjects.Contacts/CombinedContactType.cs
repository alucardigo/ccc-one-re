namespace CCC.Touch.DomainObjects.Contacts;

public class CombinedContactType
{
	public ContactType ContactType { get; set; }

	public ContactVehicleOwnerType? ContactVehicleOwnerType { get; set; }

	public CombinedContactType()
	{
	}

	public CombinedContactType(ContactType contactType, ContactVehicleOwnerType? contactVehicleOwnerType)
		: this()
	{
		ContactType = contactType;
		ContactVehicleOwnerType = contactVehicleOwnerType;
	}
}
