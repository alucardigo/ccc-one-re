using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects;

public sealed class DispatchMappingDocument
{
	public string Email { get; set; }

	public CommPreferenceType? CommPreferenceType { get; set; }

	public byte? CommPreferencePhoneIndex { get; set; }

	public Referrer PrimaryReferrer { get; set; }
}
