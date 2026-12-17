namespace CCC.Touch.Estimating.Views.Workfile.Services.EventsService.DomainObjects;

public class EventActionResult
{
	public bool Result { get; private set; }

	public string Message { get; private set; }

	public EventActionResult(bool result)
		: this(result, string.Empty)
	{
	}

	public EventActionResult(bool result, string message)
	{
		Result = result;
		Message = message;
	}
}
