namespace CCC.Touch.DomainObjects.Estimating;

public static class EstimateCompExtensions
{
	public static void IncrementAdvisorSequenceNumber(this EstimateComp estimateComp)
	{
		estimateComp.AdvisorSequenceNumber = (string.IsNullOrWhiteSpace(estimateComp.AdvisorSequenceNumber) ? "1" : (int.Parse(estimateComp.AdvisorSequenceNumber) + 1).ToString());
	}
}
