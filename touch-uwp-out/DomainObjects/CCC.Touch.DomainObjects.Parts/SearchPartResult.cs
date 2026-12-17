using CCC.APD.Estimating.DomainObjects;

namespace CCC.Touch.DomainObjects.Parts;

public class SearchPartResult
{
	public MotorGroup Group { get; set; }

	public MotorSubGroup SubGroup { get; set; }

	public MotorPart Part { get; set; }
}
