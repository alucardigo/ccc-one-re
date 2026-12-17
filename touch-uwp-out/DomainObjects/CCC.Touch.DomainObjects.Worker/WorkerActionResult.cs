namespace CCC.Touch.DomainObjects.Worker;

public enum WorkerActionResult
{
	Success = 0,
	DuplicateData = 2,
	InvalidData = 3,
	DuplicateTimecardCode = 4,
	MaximumUserCountReached = 5,
	CannotDeactivateLastUser = 6,
	IncompleteUserAgreement = 7,
	ManageUsersNeeded = 8,
	SuccessExisting = 10,
	UnknownError = 99
}
