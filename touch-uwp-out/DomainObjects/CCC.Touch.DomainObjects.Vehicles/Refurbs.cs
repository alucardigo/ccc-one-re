namespace CCC.Touch.DomainObjects.Vehicles;

public class Refurbs
{
	public bool? RefurbSubmissionStatus { get; set; }

	public RefurbCollection RefurbList { get; set; }

	public Refurbs()
	{
		RefurbList = new RefurbCollection();
	}
}
