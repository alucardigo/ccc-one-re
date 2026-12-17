using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Messages;

public sealed class InsuranceUpdatedMessage : AsyncMessageBase
{
	public InsuranceContact InsuranceContact { get; set; }

	public InsuranceUpdatedMessage(object sender, InsuranceContact insuranceContact)
		: base(sender)
	{
		Guard.RequireIsNotNull(insuranceContact, "insuranceContact");
		InsuranceContact = insuranceContact;
	}
}
