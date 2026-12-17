namespace CCC.Touch.DomainObjects.Messaging;

public sealed class MotorChapterSearchRequest
{
	public MotorChapterVehicleSearchCriteria SearchCriteria { get; set; }

	public MotorChapterSearchRequest()
	{
		SearchCriteria = new MotorChapterVehicleSearchCriteria();
	}
}
