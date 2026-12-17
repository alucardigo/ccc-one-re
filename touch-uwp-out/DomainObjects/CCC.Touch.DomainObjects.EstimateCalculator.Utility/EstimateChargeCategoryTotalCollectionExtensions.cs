using System.Linq;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Totals;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.EstimateCalculator.Utility;

public static class EstimateChargeCategoryTotalCollectionExtensions
{
	public static void IncAmount(this EstimateChargeCategoryTotalCollection totalsCollection, ChargeCategorySubType subType, SFixedDecimal sDecPrice, EstimateType effectiveStage)
	{
		totalsCollection.FindOrCreate(subType, effectiveStage).Amount += SFixedDecimal.ToDecimal(sDecPrice);
	}

	public static void IncAmount(this EstimateChargeCategoryTotalCollection totalsCollection, ChargeCategorySubType subType, decimal amount, EstimateType effectiveStage)
	{
		totalsCollection.FindOrCreate(subType, effectiveStage).Amount += amount;
	}

	public static void IncDiscount(this EstimateChargeCategoryTotalCollection totalsCollection, ChargeCategorySubType subType, SFixedDecimal sDecPrice, EstimateType effectiveStage)
	{
		totalsCollection.FindOrCreate(subType, effectiveStage).Discount += SFixedDecimal.ToDecimal(sDecPrice);
	}

	public static void IncDiscount(this EstimateChargeCategoryTotalCollection totalsCollection, ChargeCategorySubType subType, decimal amount, EstimateType effectiveStage)
	{
		totalsCollection.FindOrCreate(subType, effectiveStage).Discount += amount;
	}

	public static void IncAuxAmount(this EstimateChargeCategoryTotalCollection totalsCollection, ChargeCategorySubType subType, decimal price, EstimateType effectiveStage)
	{
		totalsCollection.FindOrCreate(subType, effectiveStage).Aux += price;
	}

	public static void IncAuxAmount(this EstimateChargeCategoryTotalCollection totalsCollection, ChargeCategorySubType subType, SFixedDecimal sDecPrice, EstimateType effectiveStage)
	{
		totalsCollection.FindOrCreate(subType, effectiveStage).Aux += SFixedDecimal.ToDecimal(sDecPrice);
	}

	public static void IncCategoryHours(this EstimateChargeCategoryTotalCollection totalsCollection, ChargeCategorySubType subType, SFixedDecimal sDecHours, EstimateType originalStage, EstimateType effectiveStage)
	{
		totalsCollection.FindOrCreate(subType, effectiveStage).FindOrCreate(originalStage).Hours += SFixedDecimal.ToDecimal(sDecHours);
	}

	public static void IncCategoryHours(this EstimateChargeCategoryTotalCollection totalsCollection, ChargeCategorySubType subType, decimal sDecHours, EstimateType originalStage, EstimateType effectiveStage)
	{
		totalsCollection.FindOrCreate(subType, effectiveStage).FindOrCreate(originalStage).Hours += sDecHours;
	}

	public static void ResetAux(this EstimateChargeCategoryTotalCollection totalsCollection)
	{
		IEnumerableExtensions.ForEach(totalsCollection, (EstimateChargeCategoryTotal x) =>
		{
			x.Aux = 0m;
		});
	}

	internal static EstimateChargeCategoryTotal FindOrCreate(this EstimateChargeCategoryTotalCollection totalsCollection, ChargeCategorySubType chargeSubType, EstimateType effectiveStage)
	{
		EstimateChargeCategoryTotal estimateChargeCategoryTotal = totalsCollection.FirstOrDefault((EstimateChargeCategoryTotal x) => x.ChargeSubType == chargeSubType);
		if (estimateChargeCategoryTotal == null)
		{
			estimateChargeCategoryTotal = new EstimateChargeCategoryTotal();
			estimateChargeCategoryTotal.ChargeSubType = chargeSubType;
			estimateChargeCategoryTotal.EffectiveStage = effectiveStage;
			totalsCollection.Add(estimateChargeCategoryTotal);
		}
		return estimateChargeCategoryTotal;
	}

	public static EstimateChargeCategoryTotal FindByType(this EstimateChargeCategoryTotalCollection totalsCollection, ChargeCategorySubType chargeSubType)
	{
		if (chargeSubType == ChargeCategorySubType.NoChrg)
		{
			return null;
		}
		return totalsCollection.FirstOrDefault((EstimateChargeCategoryTotal x) => x.ChargeSubType == chargeSubType);
	}
}
