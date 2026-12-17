namespace CCC.Touch.DomainObjects.Workfile;

public enum WorkfileUpdateResult
{
	Success,
	DataHasBeenModified,
	DuplicateData,
	LockNotOwned,
	WorkFileClosed,
	DuplicateNumber,
	DeletedWorkfile,
	UnableToCancelWorkfile,
	UnableToCancelWorkfileWithAppliedCosts
}
