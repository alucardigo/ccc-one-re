using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Profiles;

public enum ProfileComponentType
{
	InsuranceInfo = 0,
	[Display(Name = "OfficeInfo")]
	OfficeInfo = 1,
	[Display(Name = "AssignmentTypeTable")]
	AssignmentTypeTable = 2,
	AdjustmentsTable = 3,
	CatastrophesTable = 4,
	OtherChargesTable = 5,
	PartCodeTable = 6,
	PredefinedEventsTable = 7,
	PreStoredNotesTable = 8,
	ReportedByTable = 9,
	CoverageIndicatorsTable = 10,
	PredefinedEventsCompanyTable = 11,
	RoutedSystemEventsTable = 12,
	TypeOfLossTable = 13,
	EstimateRules = 14,
	Rates = 15,
	Matrix = 16,
	DisclaimerPrintingRules = 17,
	DisclaimerText = 18,
	ProfileRules = 19,
	ReportedByCompanyTable = 20,
	RecycledPartsServices = 21,
	InsuranceMandatoryFields = 22,
	ConfigureableFeatures = 23,
	StateMandatoryFields = 24,
	RestrictedClaimType = 25,
	ValuescopeOfficeIdTable = 26,
	SecondaryCompanyList = 27,
	ContactInfo = 100
}
