namespace CCC.Touch.DomainObjects.Workfile.WorkfileValidate;

public enum WorkfileValidateErrors
{
	ClaimNumberMissing,
	DriveableIndicatorMissing,
	ImagesStillLoading,
	ImagesRequired,
	InvalidImageFound,
	LossDateGreaterThanToday,
	LossDateGreaterThanAppointmentDate,
	LossDateGreaterThanInspectedDate,
	VehicleOwnerNameMissing,
	ContactNameMissing,
	SfTotalLossPrimaryImpactPointSelected,
	SfTotalLossSecondaryImpactPointSelected,
	MandatoryEventMissing
}
