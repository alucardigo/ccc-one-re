using System.Collections.Generic;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Worker;

namespace CCC.Touch.Estimating.Views.Workfile.Services;

public interface IWorkfileLocationService
{
	LocationData WorkfileLocation { get; }

	string LicenseNumber { get; }

	long ExternalLocationId { get; }

	long ExternalDlCustId { get; }

	string ExternalVantiveLocationId { get; }

	string ExternalMailboxId { get; }

	string ZipCode { get; }

	string StateCode { get; }

	byte? DisclaimerTextFontSize { get; }

	IEnumerable<WorkerSimple> ServiceWriters { get; }
}
