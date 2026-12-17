using System.Collections.Generic;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.Estimating.Totals;

public class EstimateChargeCategoryTotalCollection : List<EstimateChargeCategoryTotal>
{
	public static EstimateChargeCategoryTotalCollection operator -(EstimateChargeCategoryTotalCollection collection1, EstimateChargeCategoryTotalCollection collection2)
	{
		EstimateChargeCategoryTotalCollection estimateChargeCategoryTotalCollection = new EstimateChargeCategoryTotalCollection();
		Dictionary<ChargeCategorySubType, EstimateChargeCategoryTotal> dictionary = new Dictionary<ChargeCategorySubType, EstimateChargeCategoryTotal>();
		foreach (EstimateChargeCategoryTotal item in collection1)
		{
			dictionary.Add(item.ChargeSubType, item);
		}
		foreach (EstimateChargeCategoryTotal item2 in collection2)
		{
			EstimateChargeCategoryTotal estimateChargeCategoryTotal = null;
			if (dictionary.ContainsKey(item2.ChargeSubType))
			{
				estimateChargeCategoryTotal = dictionary[item2.ChargeSubType];
				dictionary.Remove(item2.ChargeSubType);
			}
			else
			{
				estimateChargeCategoryTotal = new EstimateChargeCategoryTotal
				{
					ChargeSubType = item2.ChargeSubType,
					EffectiveStage = item2.EffectiveStage
				};
			}
			estimateChargeCategoryTotalCollection.Add(estimateChargeCategoryTotal - item2);
		}
		foreach (EstimateChargeCategoryTotal value in dictionary.Values)
		{
			EstimateChargeCategoryTotal estimateChargeCategoryTotal2 = new EstimateChargeCategoryTotal
			{
				ChargeSubType = value.ChargeSubType,
				Amount = value.Amount,
				Hours = value.Hours,
				Discount = value.Discount,
				EffectiveStage = value.EffectiveStage
			};
			foreach (EstimateChargeCategoryStageTotal item3 in value.StageTotalCollection)
			{
				estimateChargeCategoryTotal2.StageTotalCollection.Add(new EstimateChargeCategoryStageTotal
				{
					Amount = item3.Amount,
					OriginalStage = item3.OriginalStage,
					Hours = item3.Hours
				});
			}
			estimateChargeCategoryTotalCollection.Add(estimateChargeCategoryTotal2);
		}
		return estimateChargeCategoryTotalCollection;
	}
}
