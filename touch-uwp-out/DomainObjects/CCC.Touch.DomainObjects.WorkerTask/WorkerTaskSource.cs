using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.WorkerTask;

public enum WorkerTaskSource : byte
{
	[Display(Description = "Regular Task Form")]
	RegularTaskForm = 1,
	[Display(Description = "New Appointment Form")]
	NewAppointmentForm,
	[Display(Description = "Contact Center")]
	ContactCenter
}
