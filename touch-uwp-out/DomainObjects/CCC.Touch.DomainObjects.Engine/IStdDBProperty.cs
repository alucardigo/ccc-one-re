namespace CCC.Touch.DomainObjects.Engine;

public interface IStdDBProperty
{
	void CheckLineData(IEstimateLine line, bool createOne);

	void SetPropertyDataToLineData(IEstimateLine line);

	void SetLineDataToPropertyData(IEstimateLine line);

	void SetModifyFlagsToFalse();

	object Clone();
}
