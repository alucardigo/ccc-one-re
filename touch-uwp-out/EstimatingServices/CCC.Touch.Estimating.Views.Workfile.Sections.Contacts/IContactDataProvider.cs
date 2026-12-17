using System;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.Estimating.Views.Workfile.Sections.Contacts;

public interface IContactDataProvider
{
	bool EstimatorExists { get; }

	bool InsuranceContactExists { get; }

	DateTime? LossDate { get; }

	bool InsuredContactExists { get; }

	bool IsVehicleOwnerInsured { get; }

	bool CanValidateInsuranceFields { get; }

	bool AdjusterExists { get; }

	Contact AdjusterContact { get; }

	Contact InsuredContact { get; }

	Contact VehicleOwnerContact { get; }

	Contact PrimaryContact { get; }

	string InsuranceAgent { get; }

	string InsurancePolicyNumber { get; }

	string InsurancePolicyNumberExt { get; }

	string InsuranceClaimOffice { get; }

	bool? SaveTextMessageConsentEvent { get; }

	Task<Contact[]> GetContactsAsync();
}
