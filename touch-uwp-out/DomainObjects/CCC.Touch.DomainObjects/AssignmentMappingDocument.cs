using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects;

public sealed class AssignmentMappingDocument
{
	public List<AssignmentNote> AssignmentNotes { get; set; }

	public string InspectionRequirements { get; set; }

	public string DriversLicenseNumber { get; set; }

	public string RpsReferenceId { get; set; }

	public string VisReferenceId { get; set; }

	public DateTime AssignmentCreatedDateTime { get; set; }

	public bool? AuthorizedToPay { get; set; }

	public AssignmentMappingDocument()
	{
		AssignmentNotes = new List<AssignmentNote>();
	}
}
