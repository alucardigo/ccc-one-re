using System;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.ProdSchedule;

public class WorkHoursSpecialDate
{
	public int RepairFacilityId { get; set; }

	public string WorkHoursTypeName { get; set; }

	public string Date { get; set; }

	[IgnoreDataMember]
	public DateTime ParseDate => DateTimeOffset.Parse(Date).Date;

	public bool? IsOpen { get; set; }

	public DateTime? OpenTime { get; set; }

	public DateTime? CloseTime { get; set; }

	public string DateLabel { get; set; }
}
