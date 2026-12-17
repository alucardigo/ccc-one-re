using System;

namespace CCC.Touch.DomainObjects.Rules;

public static class AftermarketPartSelectionCriteriaCollectionExtensions
{
	public static void FillDefaults(this AftermarketPartSelectionCriteriaCollection collection)
	{
		foreach (AftermarketPartSelectionCriteriaPart value in Enum.GetValues(typeof(AftermarketPartSelectionCriteriaPart)))
		{
			collection.Add(new AftermarketPartSelectionCriteria
			{
				AftermarketPart = value,
				CriteriaType = AftermarketPartSelectionCriteriaType.ShowAll
			});
		}
	}
}
