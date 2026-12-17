using System;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.ProdSchedule;

public class WorkHoursHoliday
{
	public string Date { get; set; }

	[IgnoreDataMember]
	public DateTime ParseDate => DateTimeOffset.Parse(Date).Date;

	public string Name { get; set; }
}
