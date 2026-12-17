namespace CCC.Touch.DomainObjects.Profiles;

public static class AssignmentTypeProfileElementExtensions
{
	public static int CompareTo(this AssignmentTypeProfileElement assignmentType, AssignmentTypeProfileElement other)
	{
		if (other == null || string.IsNullOrEmpty(other.Code) || string.IsNullOrEmpty(assignmentType.Code))
		{
			return 1;
		}
		return assignmentType.Code.CompareTo(other.Code);
	}
}
