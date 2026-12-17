using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Worker;

public enum TeamType
{
	[Display(Description = "Hourly - Includes only hourly employees")]
	HourlyEmployees = 1,
	[Display(Description = "Flat Rate/Commission - Includes any type of employee")]
	AnyEmployees
}
