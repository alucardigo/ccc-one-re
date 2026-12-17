using System.Linq;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Rates.Extensions;

public static class MatrixStructExtensions
{
	public static MatrixHistory FindRateHistoryByType(this MatrixStruct matrixStruct, PanelType panelType)
	{
		return matrixStruct.History.FirstOrDefault((MatrixHistory x) => x.PanelType == panelType);
	}

	public static MatrixItem GetMatrixOfHistory(this MatrixStruct matrixStruct, PanelType panelType, EstimateType effectiveStage, EstimateType originalStage)
	{
		MatrixItem result = null;
		MatrixHistory matrixHistory = matrixStruct.FindRateHistoryByType(panelType);
		if (matrixHistory != null)
		{
			result = matrixHistory.GetMatrix(effectiveStage, originalStage);
		}
		return result;
	}

	public static MatrixItem UpsertMatrixOfHistory(this MatrixStruct matrixStruct, PanelType panelType, EstimateType effectiveStage, EstimateType originalStage)
	{
		MatrixItem matrixItem = null;
		MatrixHistory matrixHistory = matrixStruct.FindRateHistoryByType(panelType);
		if (matrixHistory != null)
		{
			matrixHistory.UpsertEntry(effectiveStage, originalStage, out var created, out matrixItem);
			if (created)
			{
				EstimateType lastMatrixEffectiveStage = matrixStruct.GetLastMatrixEffectiveStage();
				MatrixItem matrix = matrixHistory.GetMatrix(lastMatrixEffectiveStage, lastMatrixEffectiveStage);
				matrixItem.Copy(matrix, effectiveStage, originalStage);
				matrixStruct.buildMatrixHistory(effectiveStage, originalStage);
			}
		}
		return matrixItem;
	}

	private static void buildMatrixHistory(this MatrixStruct matrixStruct, EstimateType effectiveStage, EstimateType originalStage)
	{
		EstimateType lastMatrixEffectiveStage = matrixStruct.GetLastMatrixEffectiveStage();
		foreach (MatrixHistory item in matrixStruct.History)
		{
			MatrixItem matrixItem = item.Matrices.Find((MatrixItem r) => r.OriginalStage == (int)originalStage && r.EffectiveStage == (int)effectiveStage);
			if (matrixItem == null)
			{
				item.UpsertEntry(effectiveStage, originalStage, out var _, out matrixItem);
				MatrixItem matrix = item.GetMatrix(lastMatrixEffectiveStage, lastMatrixEffectiveStage);
				matrixItem.Copy(matrix, effectiveStage, originalStage);
			}
			if (item.LastMatrix.EffectiveStage != (int)effectiveStage || item.LastMatrix.OriginalStage != (int)originalStage)
			{
				item.LastMatrix = matrixItem.ToLastMarixItem();
			}
		}
	}

	public static EstimateType GetLastMatrixEffectiveStage(this MatrixStruct matrixStruct)
	{
		foreach (MatrixHistory item in matrixStruct.History)
		{
			if (item.LastMatrix != null)
			{
				return (EstimateType)item.LastMatrix.EffectiveStage;
			}
		}
		return EstimateType.NoEstimate;
	}

	public static PdrChargeType? GetPdrChargeType(this MatrixStruct matrixStruct, EstimateType effectiveStage, EstimateType originalStage, PanelType? panelType = null)
	{
		if (panelType.HasValue)
		{
			MatrixHistory matrixHistory = matrixStruct.History.FirstOrDefault((MatrixHistory m) => m.PanelType == panelType);
			Guard.RequireIsNotNull(matrixHistory, "matrixHistory");
			MatrixItem matrix = matrixHistory.GetMatrix(effectiveStage, originalStage);
			Guard.RequireIsNotNull(matrix, "matrixItem");
			return matrix.ChargeType;
		}
		if (matrixStruct.History.Count > 0)
		{
			MatrixItem matrix2 = matrixStruct.History[0].GetMatrix(effectiveStage, originalStage);
			if (matrix2 != null)
			{
				return matrix2.ChargeType;
			}
		}
		return null;
	}

	public static void CreateEntry(this MatrixStruct matrixStruct, EstimateType effectiveStage, EstimateType originalStage, EstimateType copyFromEffStage)
	{
		foreach (MatrixHistory item in matrixStruct.History)
		{
			bool created = false;
			MatrixItem matrixItem = null;
			item.UpsertEntry(effectiveStage, originalStage, out created, out matrixItem);
			if (created)
			{
				item.GetMatrix(copyFromEffStage, copyFromEffStage).Copy(matrixItem, effectiveStage, originalStage);
				matrixStruct.buildMatrixHistory(effectiveStage, originalStage);
			}
		}
	}

	public static void ResetMatrixData(this MatrixStruct matrixStruct, EstimateType effectiveStage, EstimateType originalStage, bool resetChargeType, PdrChargeType chargeType, bool resetTaxable, bool isTaxable, bool clearMatrixValues)
	{
		if (matrixStruct.History.Count == 0)
		{
			return;
		}
		foreach (MatrixHistory item in matrixStruct.History)
		{
			MatrixItem matrix = item.GetMatrix(effectiveStage, originalStage);
			if (matrix != null)
			{
				if (resetChargeType)
				{
					matrix.ChargeType = chargeType;
				}
				if (resetTaxable)
				{
					matrix.IsTaxable = isTaxable;
				}
				if (clearMatrixValues)
				{
					matrix.ResetMatrix(0);
				}
			}
		}
	}

	public static void CreateRpd(this MatrixStruct matrixStruct, EstimateType estimateStage)
	{
		foreach (MatrixHistory item in matrixStruct.History)
		{
			item.CreateRpd(estimateStage);
		}
	}

	public static void CreateUpd(this MatrixStruct matrixStruct, EstimateType estimateStage)
	{
		foreach (MatrixHistory item in matrixStruct.History)
		{
			item.CreateUpd(estimateStage);
		}
	}
}
