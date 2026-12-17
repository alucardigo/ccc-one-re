using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Estimating.Totals;

public class EstimateChargeCategoryStageTotalCollection : List<EstimateChargeCategoryStageTotal>
{
	public static EstimateChargeCategoryStageTotalCollection operator -(EstimateChargeCategoryStageTotalCollection collection1, EstimateChargeCategoryStageTotalCollection collection2)
	{
		EstimateChargeCategoryStageTotalCollection estimateChargeCategoryStageTotalCollection = new EstimateChargeCategoryStageTotalCollection();
		Dictionary<EstimateType, EstimateChargeCategoryStageTotal> dictionary = new Dictionary<EstimateType, EstimateChargeCategoryStageTotal>();
		foreach (EstimateChargeCategoryStageTotal item in collection1)
		{
			dictionary.Add(item.OriginalStage, item);
		}
		foreach (EstimateChargeCategoryStageTotal item2 in collection2)
		{
			EstimateChargeCategoryStageTotal estimateChargeCategoryStageTotal = null;
			if (dictionary.ContainsKey(item2.OriginalStage))
			{
				estimateChargeCategoryStageTotal = dictionary[item2.OriginalStage];
				dictionary.Remove(item2.OriginalStage);
			}
			else
			{
				estimateChargeCategoryStageTotal = new EstimateChargeCategoryStageTotal
				{
					OriginalStage = item2.OriginalStage
				};
			}
			estimateChargeCategoryStageTotalCollection.Add(estimateChargeCategoryStageTotal - item2);
		}
		foreach (EstimateChargeCategoryStageTotal value in dictionary.Values)
		{
			estimateChargeCategoryStageTotalCollection.Add(new EstimateChargeCategoryStageTotal
			{
				OriginalStage = value.OriginalStage,
				Hours = value.Hours,
				Amount = value.Amount
			});
		}
		return estimateChargeCategoryStageTotalCollection;
	}
}
