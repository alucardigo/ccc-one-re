using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.DomainObjects.Contacts;

public class InsuranceContact
{
	public InsuranceData InsuranceData { get; set; }

	public LossInformation LossInformation { get; set; }

	public PayerType? PayerType { get; set; }

	public ClaimType ClaimType { get; set; }

	public bool EstimateHasBeenLocked { get; set; }
}
