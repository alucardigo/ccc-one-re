using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Worker;

public enum WagePayType
{
	[Display(Name = "Salary")]
	Salary = 1,
	[Display(Name = "Hourly")]
	Hourly,
	[Display(Name = "Flat Rate / Commission")]
	FlatRate
}
