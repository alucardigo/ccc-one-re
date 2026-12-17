using System.Linq;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Totals;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rates.Extensions;

namespace CCC.Touch.DomainObjects.EstimateCalculator.Utility;

internal static class EstimateChargeCategoryTotalExtensions
{
	internal static EstimateChargeCategoryStageTotal FindOrCreate(this EstimateChargeCategoryTotal ccTotal, EstimateType originalStage)
	{
		EstimateChargeCategoryStageTotal estimateChargeCategoryStageTotal = ccTotal.StageTotalCollection.FirstOrDefault((EstimateChargeCategoryStageTotal x) => x.OriginalStage == originalStage);
		if (estimateChargeCategoryStageTotal == null)
		{
			estimateChargeCategoryStageTotal = new EstimateChargeCategoryStageTotal();
			estimateChargeCategoryStageTotal.OriginalStage = originalStage;
			ccTotal.StageTotalCollection.Add(estimateChargeCategoryStageTotal);
		}
		return estimateChargeCategoryStageTotal;
	}

	internal static void Combine(this EstimateChargeCategoryTotal ccTotal, RateStruct rateStruct)
	{
		ChargeCategory chargeCategory = rateStruct.FindChargeCategoryBySubType(ccTotal.ChargeSubType);
		if (chargeCategory == null || ccTotal.StageTotalCollection.Count == 0)
		{
			return;
		}
		foreach (EstimateChargeCategoryStageTotal item in ccTotal.StageTotalCollection)
		{
			if (item != null)
			{
				SFixedDecimal sFixedDecimal = SFixedDecimal.From(chargeCategory.GetRate(ccTotal.EffectiveStage, item.OriginalStage), 3);
				SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(item.Hours, 1);
				SFixedDecimal sFixedDecimal3 = sFixedDecimal2 * sFixedDecimal;
				decimal amount = SFixedDecimal.ToDecimal(sFixedDecimal3);
				item.Amount = amount;
				SFixedDecimal dec = SFixedDecimal.From(ccTotal.Hours);
				SFixedDecimal dec2 = SFixedDecimal.From(ccTotal.Amount);
				dec += sFixedDecimal2;
				dec2 += sFixedDecimal3;
				ccTotal.Hours = SFixedDecimal.ToDecimal(dec);
				ccTotal.Amount = SFixedDecimal.ToDecimal(dec2);
			}
		}
		if (chargeCategory.Type != ChargeCategoryType.Parts)
		{
			SFixedDecimal sFixedDecimal4 = SFixedDecimalFactory.CreateHundredForTwoDecimal();
			SFixedDecimal sFixedDecimal5 = SFixedDecimal.From(chargeCategory.GetDiscount(ccTotal.EffectiveStage, ccTotal.EffectiveStage), 3);
			SFixedDecimal source = sFixedDecimal5 / sFixedDecimal4;
			sFixedDecimal5.AssignFrom(source);
			SFixedDecimal sFixedDecimal6 = new SFixedDecimal(0L, 2);
			source = SFixedDecimal.From(ccTotal.Amount);
			sFixedDecimal6.AssignFrom(source);
			SFixedDecimal sFixedDecimal7 = new SFixedDecimal(0L, 2);
			source = SFixedDecimal.From(ccTotal.Discount);
			sFixedDecimal7.AssignFrom(source);
			source = sFixedDecimal6 * sFixedDecimal5;
			sFixedDecimal7.AssignFrom(source);
			source = sFixedDecimal6 - sFixedDecimal7;
			sFixedDecimal6.AssignFrom(source);
			ccTotal.Amount = SFixedDecimal.ToDecimal(sFixedDecimal6);
			ccTotal.Discount = SFixedDecimal.ToDecimal(sFixedDecimal7);
		}
	}
}
