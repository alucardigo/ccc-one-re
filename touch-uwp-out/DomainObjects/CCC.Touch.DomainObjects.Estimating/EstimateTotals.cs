using CCC.Touch.DomainObjects.Estimating.Totals;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Estimating;

public class EstimateTotals
{
	private decimal _subTotal;

	private decimal _laborHours;

	private decimal _matHours;

	public EstimateType EffectiveStage { get; set; }

	public EstimateChargeCategoryTotalCollection ChargeCategoryTotalCollection { get; set; }

	public EstimateChargeCategoryTotalCollection SubletGlassChargeCategoryTotalCollection { get; set; }

	public EstimateTaxTotalCollection TaxTotalCollection { get; set; }

	public EstimateTaxTotalCollection WithoutSubletGlassTaxTotalCollection { get; set; }

	public decimal PartStandard { get; set; }

	public decimal PartStdGlassNoAdjustment { get; set; }

	public decimal PartMisc { get; set; }

	public decimal PartMiscNonTaxedGlassNoAdjustment { get; set; }

	public decimal PartMiscNonTaxed { get; set; }

	public decimal PartMiscTaxedGlassNoAdjustment { get; set; }

	public decimal PartGlass { get; set; }

	public decimal PartGlassNoAdjustment { get; set; }

	public decimal PartOther { get; set; }

	public decimal GlassDiscountAmount { get; set; }

	public decimal PartDiscountAmount { get; set; }

	public decimal PartMarkupAmount { get; set; }

	public decimal LaborSubtotal { get; set; }

	public decimal PartsSubtotal { get; set; }

	public decimal MaterialsSubtotal { get; set; }

	public decimal MiscSubtotal { get; set; }

	public decimal PretaxDiscount { get; set; }

	public decimal TaxesSubtotal { get; set; }

	public decimal RepairCostTotal { get; set; }

	public decimal BettermentTotal { get; set; }

	public decimal NetCost { get; set; }

	public decimal TotalLossThresholdAmount { get; set; }

	public decimal PaintMaterialCapAmount { get; set; }

	public bool PaintMaterialOverCap { get; set; }

	public decimal SubletGlassBeforeTax { get; set; }

	public decimal SubletGlassTaxAdjustment { get; set; }

	public decimal NetCostWithoutSubletGlass => NetCost - SubletGlassBeforeTax - SubletGlassTaxAdjustment;

	public decimal SubTotal
	{
		get
		{
			return _subTotal;
		}
		set
		{
			_subTotal = value;
		}
	}

	public decimal LaborHours
	{
		get
		{
			return _laborHours;
		}
		set
		{
			_laborHours = value;
		}
	}

	public decimal MaterialHours
	{
		get
		{
			return _matHours;
		}
		set
		{
			_matHours = value;
		}
	}

	public EstimateTotals()
	{
		EffectiveStage = EstimateType.Default;
		ChargeCategoryTotalCollection = new EstimateChargeCategoryTotalCollection();
		SubletGlassChargeCategoryTotalCollection = new EstimateChargeCategoryTotalCollection();
		TaxTotalCollection = new EstimateTaxTotalCollection();
		WithoutSubletGlassTaxTotalCollection = new EstimateTaxTotalCollection();
	}

	public void Calculate()
	{
		decimal num = 0m;
		decimal num2 = 0m;
		decimal num3 = 0m;
		decimal num4 = 0m;
		decimal laborHours = 0m;
		decimal materialHours = 0m;
		foreach (EstimateChargeCategoryTotal item in ChargeCategoryTotalCollection)
		{
			switch (item.ChargeSubType)
			{
			case ChargeCategorySubType.LbrBody:
			case ChargeCategorySubType.LbrPaint:
			case ChargeCategorySubType.LbrMechanical:
			case ChargeCategorySubType.LbrFrame:
			case ChargeCategorySubType.LbrStructural:
			case ChargeCategorySubType.LbrDiagnostic:
			case ChargeCategorySubType.LbrElectrical:
			case ChargeCategorySubType.LbrGlass:
			case ChargeCategorySubType.LbrPdr:
			case ChargeCategorySubType.LbrUser1:
			case ChargeCategorySubType.LbrUser2:
			case ChargeCategorySubType.LbrUser3:
			case ChargeCategorySubType.LbrUser4:
				num += item.Amount;
				laborHours += item.Hours;
				break;
			case ChargeCategorySubType.MatBodySupplies:
			case ChargeCategorySubType.MatPaint:
			case ChargeCategorySubType.MatClearCoat:
				num2 += item.Amount;
				materialHours += item.Hours;
				break;
			case ChargeCategorySubType.PartStd:
			case ChargeCategorySubType.PartMiscTaxed:
			case ChargeCategorySubType.PartMiscUntaxed:
				num3 += item.Amount;
				break;
			case ChargeCategorySubType.MiscEpc:
			case ChargeCategorySubType.MiscStorage:
			case ChargeCategorySubType.MiscTLoss:
			case ChargeCategorySubType.MiscTowing:
			case ChargeCategorySubType.MiscUser1:
			case ChargeCategorySubType.MiscUser2:
			case ChargeCategorySubType.MiscUser3:
			case ChargeCategorySubType.MiscUser4:
				num4 += item.Amount;
				break;
			}
		}
		SubTotal = num + num4 + num3 + num2;
		LaborHours = laborHours;
		MaterialHours = materialHours;
	}

	public override string ToString()
	{
		return new
		{
			PartStandard, PartStdGlassNoAdjustment, PartMisc, PartMiscNonTaxedGlassNoAdjustment, PartMiscNonTaxed, PartMiscTaxedGlassNoAdjustment, PartGlass, PartGlassNoAdjustment, PartOther, GlassDiscountAmount,
			PartDiscountAmount, PartMarkupAmount, LaborSubtotal, PartsSubtotal, MaterialsSubtotal, MiscSubtotal, PretaxDiscount, TaxesSubtotal, RepairCostTotal, BettermentTotal,
			NetCost, TotalLossThresholdAmount, PaintMaterialCapAmount, PaintMaterialOverCap, SubletGlassBeforeTax, SubletGlassTaxAdjustment, SubTotal, LaborHours, MaterialHours
		}.ToString();
	}

	public static EstimateTotals operator -(EstimateTotals total1, EstimateTotals total2)
	{
		return new EstimateTotals
		{
			PartStandard = total1.PartStandard - total2.PartStandard,
			PartStdGlassNoAdjustment = total1.PartStdGlassNoAdjustment - total2.PartStdGlassNoAdjustment,
			PartMisc = total1.PartMisc - total2.PartMisc,
			PartMiscNonTaxedGlassNoAdjustment = total1.PartMiscNonTaxedGlassNoAdjustment - total2.PartMiscNonTaxedGlassNoAdjustment,
			PartMiscNonTaxed = total1.PartMiscNonTaxed - total2.PartMiscNonTaxed,
			PartMiscTaxedGlassNoAdjustment = total1.PartMiscTaxedGlassNoAdjustment - total2.PartMiscTaxedGlassNoAdjustment,
			PartGlass = total1.PartGlass - total2.PartGlass,
			PartGlassNoAdjustment = total1.PartGlassNoAdjustment - total2.PartGlassNoAdjustment,
			PartOther = total1.PartOther - total2.PartOther,
			GlassDiscountAmount = total1.GlassDiscountAmount - total2.GlassDiscountAmount,
			PartDiscountAmount = total1.PartDiscountAmount - total2.PartDiscountAmount,
			PartMarkupAmount = total1.PartMarkupAmount - total2.PartMarkupAmount,
			LaborSubtotal = total1.LaborSubtotal - total2.LaborSubtotal,
			PartsSubtotal = total1.PartsSubtotal - total2.PartsSubtotal,
			MaterialsSubtotal = total1.MaterialsSubtotal - total2.MaterialsSubtotal,
			MiscSubtotal = total1.MiscSubtotal - total2.MiscSubtotal,
			PretaxDiscount = total1.PretaxDiscount - total2.PretaxDiscount,
			TaxesSubtotal = total1.TaxesSubtotal - total2.TaxesSubtotal,
			RepairCostTotal = total1.RepairCostTotal - total2.RepairCostTotal,
			BettermentTotal = total1.BettermentTotal - total2.BettermentTotal,
			NetCost = total1.NetCost - total2.NetCost,
			TotalLossThresholdAmount = total1.TotalLossThresholdAmount - total2.TotalLossThresholdAmount,
			PaintMaterialCapAmount = total1.PaintMaterialCapAmount - total2.PaintMaterialCapAmount,
			PaintMaterialOverCap = false,
			SubletGlassBeforeTax = total1.SubletGlassBeforeTax - total2.SubletGlassBeforeTax,
			SubletGlassTaxAdjustment = total1.SubletGlassTaxAdjustment - total2.SubletGlassTaxAdjustment,
			SubTotal = total1.SubTotal - total2.SubTotal,
			LaborHours = total1.LaborHours - total2.LaborHours,
			MaterialHours = total1.MaterialHours - total2.MaterialHours,
			ChargeCategoryTotalCollection = total1.ChargeCategoryTotalCollection - total2.ChargeCategoryTotalCollection,
			TaxTotalCollection = total1.TaxTotalCollection - total2.TaxTotalCollection
		};
	}

	public void Set(EstimateTotals newEstimateTotals)
	{
		Guard.RequireIsNotNull(newEstimateTotals, "newEstimateTotals");
		Copier<EstimateTotals>.CopyTo(newEstimateTotals, this);
	}

	public void Reset()
	{
		Copier<EstimateTotals>.CopyTo(new EstimateTotals(), this);
	}
}
