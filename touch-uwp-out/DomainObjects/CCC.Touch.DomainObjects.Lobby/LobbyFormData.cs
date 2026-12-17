using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Lobby;

public sealed class LobbyFormData
{
	public long? Id { get; set; }

	public LobbyVisitReason VisitReason { get; set; }

	public LobbyFormStatus Status { get; set; }

	public string LanguageCode { get; set; }

	public string ReferralSource { get; set; }

	public string ReferralSourceValue { get; set; }

	public LobbyIntentType? RepairIntent { get; set; }

	public LobbyIntentType? RentalIntent { get; set; }

	public bool? OtherEstimateExists { get; set; }

	public bool? OtherEstimateFromInsurance { get; set; }

	public bool? OtherEstimateFromShop { get; set; }

	public string Concerns { get; set; }

	public bool? IsClaimFiled { get; set; }

	public bool? IsClaimPartyClaimant { get; set; }

	public bool? ClaimAssistanceNeeded { get; set; }

	public string CompanyName { get; set; }

	public ContactName Name { get; set; }

	public ContactAddress Address { get; set; }

	public ContactPhone PrimaryPhoneNumber { get; set; }

	public ContactPhone AlternatePhoneNumber { get; set; }

	public string Email { get; set; }

	public CommPreferenceType? CommPreference { get; set; }

	public short VehicleYear { get; set; }

	public string VehicleMakeName { get; set; }

	public string VehicleModelName { get; set; }

	public string InsuranceCompanyName { get; set; }

	public string ClaimNumber { get; set; }

	public decimal? DeductibleAmount { get; set; }

	public LobbyFormData()
	{
		Name = new ContactName();
		Address = new ContactAddress();
		PrimaryPhoneNumber = new ContactPhone();
		AlternatePhoneNumber = null;
	}
}
