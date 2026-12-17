using System;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class GetWorkHoursCalendarRequest
{
	public int RepairFacilityId { get; set; }

	public string WorkHoursTypeName { get; set; }

	public DateTime BeginDate { get; set; }

	public DateTime EndDate { get; set; }
}
