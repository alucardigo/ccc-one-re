using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Rates.Extensions;

public static class MatrixHistoryExtensions
{
	public static PdrChargeType? GetChargeType(this MatrixHistory matrixHistory, EstimateType effectiveStage, EstimateType originalStage)
	{
		if (matrixHistory == null || matrixHistory.Matrices.Count == 0)
		{
			return null;
		}
		return matrixHistory.GetMatrix(effectiveStage, originalStage).ChargeType;
	}

	public static bool? IsTaxable(this MatrixHistory matrixHistory, EstimateType effectiveStage, EstimateType originalStage)
	{
		if (matrixHistory == null || matrixHistory.Matrices.Count == 0)
		{
			return null;
		}
		return matrixHistory.GetMatrix(effectiveStage, originalStage).IsTaxable;
	}

	public static MatrixItem GetMatrix(this MatrixHistory matrixHistory, EstimateType effectiveStage, EstimateType originalStage)
	{
		MatrixItem result = null;
		Guard.Require(originalStage <= effectiveStage, "Invalid effective stage [{0}] detected based on original stage [{0}].", effectiveStage, originalStage);
		switch (originalStage)
		{
		case EstimateType.UnrelatedPriorDamage:
			return matrixHistory.UpdMatrix;
		case EstimateType.RelatedPriorDamage:
			return matrixHistory.RpdMatrix;
		default:
			foreach (MatrixItem matrix in matrixHistory.Matrices)
			{
				if (matrix.EffectiveStage == (int)effectiveStage && matrix.OriginalStage == (int)originalStage)
				{
					result = matrix;
					break;
				}
				if (matrix.EffectiveStage == matrix.OriginalStage && matrix.OriginalStage <= (int)originalStage)
				{
					result = matrix;
				}
				else if (matrix.OriginalStage == (int)originalStage && matrix.EffectiveStage <= (int)effectiveStage)
				{
					result = matrix;
				}
				else if (matrix.OriginalStage >= (int)originalStage && matrix.EffectiveStage >= (int)effectiveStage)
				{
					break;
				}
			}
			return result;
		}
	}

	public static void CreateRpd(this MatrixHistory matrixHistory, EstimateType estimateStage)
	{
		MatrixItem matrix = matrixHistory.GetMatrix(estimateStage, estimateStage);
		matrixHistory.UpsertEntry(EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage, out var _, out var matrixItem);
		matrixItem.Copy(matrix, EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage);
	}

	public static void CreateUpd(this MatrixHistory matrixHistory, EstimateType estimateStage)
	{
		MatrixItem matrix = matrixHistory.GetMatrix(estimateStage, estimateStage);
		matrixHistory.UpsertEntry(EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage, out var _, out var matrixItem);
		matrixItem.Copy(matrix, EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage);
	}

	public static void UpsertEntry(this MatrixHistory matrixHistory, EstimateType effectiveStage, EstimateType originalStage, out bool created, out MatrixItem matrixItem)
	{
		created = false;
		matrixItem = null;
		if (originalStage > effectiveStage)
		{
			return;
		}
		if (originalStage == EstimateType.UnrelatedPriorDamage)
		{
			if (matrixHistory.UpdMatrix == null)
			{
				created = true;
				matrixHistory.UpdMatrix = new MatrixUpdRateItem();
			}
			matrixItem = matrixHistory.UpdMatrix;
			return;
		}
		if (originalStage == EstimateType.RelatedPriorDamage)
		{
			if (matrixHistory.RpdMatrix == null)
			{
				created = true;
				matrixHistory.RpdMatrix = new MatrixRpdRateItem();
			}
			matrixItem = matrixHistory.RpdMatrix;
			return;
		}
		matrixItem = matrixHistory.Matrices.Find((MatrixItem r) => r.OriginalStage == (int)originalStage && r.EffectiveStage == (int)effectiveStage);
		if (matrixItem == null)
		{
			matrixItem = new MatrixItem
			{
				IsTaxable = false,
				OriginalStage = (int)originalStage,
				EffectiveStage = (int)effectiveStage
			};
			created = true;
			matrixHistory.Matrices.Add(matrixItem);
		}
	}
}
