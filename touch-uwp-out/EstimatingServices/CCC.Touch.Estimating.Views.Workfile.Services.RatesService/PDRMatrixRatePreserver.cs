using System.Collections.Generic;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rates.Extensions;

namespace CCC.Touch.Estimating.Views.Workfile.Services.RatesService;

internal class PDRMatrixRatePreserver
{
	private class MatrixPreserver
	{
		private readonly List<int> _hoursUpperLimit = new List<int>();

		private readonly List<int> _dollarsUpperLimit = new List<int>();

		private readonly List<decimal[]> _hoursMatrix = new List<decimal[]>();

		private readonly List<decimal[]> _dollarsMatrix = new List<decimal[]>();

		private bool _hoursTaxable;

		private bool _dollarsTaxable;

		public void RestoreMatrix(PdrChargeType chargeType, MatrixStruct matrixStruct, EstimateType estimateStage, EstimateType currentEstimateStage, PanelType type)
		{
			List<decimal[]> list = ((chargeType == PdrChargeType.Dollar) ? _dollarsMatrix : _hoursMatrix);
			List<int> list2 = ((chargeType == PdrChargeType.Dollar) ? _dollarsUpperLimit : _hoursUpperLimit);
			if (list.Count != 0 && _dollarsUpperLimit.Count != 0)
			{
				MatrixItem matrixOfHistory = matrixStruct.GetMatrixOfHistory(type, estimateStage, currentEstimateStage);
				matrixOfHistory.IsTaxable = ((chargeType == PdrChargeType.Dollar) ? _dollarsTaxable : _hoursTaxable);
				for (int i = 0; i < list.Count; i++)
				{
					matrixOfHistory.SetRangeUpperLimit(i, list2[i]);
					matrixOfHistory.SetMatrixValue(i, 0, list[i][0]);
					matrixOfHistory.SetMatrixValue(i, 1, list[i][1]);
					matrixOfHistory.SetMatrixValue(i, 2, list[i][2]);
					matrixOfHistory.SetMatrixValue(i, 3, list[i][3]);
				}
			}
		}

		public void StoreMatrix(PdrChargeType chargeType, MatrixStruct matrixStruct, EstimateType estimateStage, EstimateType currentEstimateStage, PanelType type)
		{
			List<decimal[]> list = ((chargeType == PdrChargeType.Dollar) ? _dollarsMatrix : _hoursMatrix);
			List<int> list2 = ((chargeType == PdrChargeType.Dollar) ? _dollarsUpperLimit : _hoursUpperLimit);
			list.Clear();
			list2.Clear();
			MatrixItem matrixOfHistory = matrixStruct.GetMatrixOfHistory(type, estimateStage, currentEstimateStage);
			if (chargeType == PdrChargeType.Dollar)
			{
				_dollarsTaxable = matrixOfHistory.IsTaxable;
			}
			else
			{
				_hoursTaxable = matrixOfHistory.IsTaxable;
			}
			for (int i = 0; i < matrixOfHistory.RowCollection.Count; i++)
			{
				list2.Add(matrixOfHistory.GetRangeUpperLimit(i));
				decimal[] item = new decimal[4]
				{
					matrixOfHistory.GetMatrixValue(i, 0),
					matrixOfHistory.GetMatrixValue(i, 1),
					matrixOfHistory.GetMatrixValue(i, 2),
					matrixOfHistory.GetMatrixValue(i, 3)
				};
				list.Add(item);
			}
		}
	}

	private readonly Dictionary<PanelType, MatrixPreserver> _store = new Dictionary<PanelType, MatrixPreserver>();

	public void RestoreMatrix(PdrChargeType chargeType, MatrixStruct matrixStruct, EstimateType estimateStage, EstimateType currentEstimateStage, PanelType type)
	{
		if (_store.ContainsKey(type))
		{
			_store[type].RestoreMatrix(chargeType, matrixStruct, estimateStage, currentEstimateStage, type);
		}
	}

	public void StoreMatrix(PdrChargeType chargeType, MatrixStruct matrixStruct, EstimateType estimateStage, EstimateType currentEstimateStage, PanelType type)
	{
		if (!_store.ContainsKey(type))
		{
			_store.Add(type, new MatrixPreserver());
		}
		_store[type].StoreMatrix(chargeType, matrixStruct, estimateStage, currentEstimateStage, type);
	}
}
