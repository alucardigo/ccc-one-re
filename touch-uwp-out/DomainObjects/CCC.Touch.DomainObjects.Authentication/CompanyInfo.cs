using System;

namespace CCC.Touch.DomainObjects.Authentication;

public class CompanyInfo
{
	public string Name { get; set; }

	public string TypeOf { get; set; }

	public int ExternalId { get; set; }

	public int ContractedUsers { get; set; }

	public int RemainingUsers { get; set; }

	public FeaturesCollection Features { get; set; }

	public CabModuleDescriptionCollection CabModules { get; set; }

	public int Id { get; set; }

	public bool CanSubmitFeedback { get; set; }

	public bool NewAgreementExists { get; set; }

	public Guid DataStorageKey { get; set; }

	public LocationsCollection Locations { get; set; }

	public LocationsWithIncompleteFirstUseSectionsCollection IncompleteFirstUseSectionLocations { get; set; }

	public ActiveAgreementTypesCollection ActiveAgreementTypes { get; set; }

	public bool HasArchivedWorkfiles { get; set; }

	public CompanyInfo()
	{
		Features = new FeaturesCollection();
		Locations = new LocationsCollection();
		CabModules = new CabModuleDescriptionCollection();
		IncompleteFirstUseSectionLocations = new LocationsWithIncompleteFirstUseSectionsCollection();
		ActiveAgreementTypes = new ActiveAgreementTypesCollection();
	}
}
