using System;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Workfile;

public class AdminComp
{
	public InsuranceData InsuranceData { get; set; }

	public RepairInformation RepairInformation { get; set; }

	public InspectionInformation InspectionInformation { get; set; }

	public LossInformation LossInformation { get; set; }

	public ContactCollection Parties { get; set; }

	public AccidentStatementCollection AccidentStatements { get; set; }

	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public AdminComp()
	{
		ClientID = Guid.NewGuid();
	}
}
