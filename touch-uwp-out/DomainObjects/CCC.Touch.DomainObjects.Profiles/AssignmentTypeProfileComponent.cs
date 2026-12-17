namespace CCC.Touch.DomainObjects.Profiles;

public sealed class AssignmentTypeProfileComponent
{
	public AssignmentTypeProfileElementCollection AssignmentTypes { get; set; }

	public AssignmentTypeProfileComponent()
	{
		AssignmentTypes = new AssignmentTypeProfileElementCollection();
	}
}
