namespace CCC.Touch.DomainObjects;

public sealed class MotorChapterSearchOptions
{
	public MotorChapterSearchFilter Filter { get; set; }

	public bool? LeftOnlyParts { get; set; }

	public bool? RightOnlyParts { get; set; }

	public MotorChapterSearchOptions()
	{
		Filter = MotorChapterSearchFilter.ByVehicleAndOptions;
	}
}
