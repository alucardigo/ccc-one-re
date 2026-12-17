namespace CCC.Touch.DomainObjects.Rules;

public sealed class AftermarketPartSelectionCriteria
{
	public AftermarketPartSelectionCriteriaPart AftermarketPart { get; set; }

	public AftermarketPartSelectionCriteriaType CriteriaType { get; set; }

	public AftermarketPartSelectionCriteria()
	{
		CriteriaType = AftermarketPartSelectionCriteriaType.ShowAll;
	}
}
