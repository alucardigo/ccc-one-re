namespace CCC.Touch.DomainObjects.Assignments;

public class AssignmentWorkType
{
	public string Code { get; private set; }

	public string Description { get; private set; }

	public string CCCStandardCode { get; private set; }

	public AssignmentWorkType(string code, string description, string cccStandardCode)
	{
		Code = code;
		Description = description;
		CCCStandardCode = cccStandardCode;
	}

	public override bool Equals(object obj)
	{
		if (!(obj is AssignmentWorkType assignmentWorkType))
		{
			return false;
		}
		if (Code == assignmentWorkType.Code && Description == assignmentWorkType.Description)
		{
			return CCCStandardCode == assignmentWorkType.CCCStandardCode;
		}
		return false;
	}

	public override int GetHashCode()
	{
		return ((17 * 31 + Code.GetHashCode()) * 31 + Description.GetHashCode()) * 31 + CCCStandardCode.GetHashCode();
	}
}
