using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Messages;

public sealed class ContactUpdatedMessage : AsyncMessageBase
{
	public Contact Contact { get; set; }

	public InsuranceContact InsuranceContact { get; set; }

	public string PropertyName { get; set; }

	public ContactUpdatedMessage(object sender, Contact contact, InsuranceContact insuranceContact = null, string propertyName = null)
		: base(sender)
	{
		Guard.RequireIsNotNull(contact, "contact");
		Contact = contact;
		PropertyName = propertyName;
		InsuranceContact = insuranceContact;
	}
}
