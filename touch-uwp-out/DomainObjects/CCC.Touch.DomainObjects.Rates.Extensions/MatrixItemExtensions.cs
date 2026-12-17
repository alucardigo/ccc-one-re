using System;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Rates.Extensions;

public static class MatrixItemExtensions
{
	private const int DentRangeEndingNumber = 999;

	private const int NumberOfRanges = 15;

	public static int GetRangeUpperLimit(this MatrixItem matrixItem, int rowNumber)
	{
		return matrixItem.RowCollection[rowNumber].UpperLimit;
	}

	public static decimal GetMatrixValue(this MatrixItem matrixItem, int rowNumber, int columnNumber)
	{
		MatrixRow matrixRow = matrixItem.RowCollection[rowNumber];
		return columnNumber switch
		{
			0 => matrixRow.Dime, 
			1 => matrixRow.Nickel, 
			2 => matrixRow.Quarter, 
			3 => matrixRow.Half, 
			_ => throw new ArgumentOutOfRangeException("Unknown Matrix column"), 
		};
	}

	public static void SetRangeUpperLimit(this MatrixItem matrixItem, int rowNumber, int newRange)
	{
		MatrixRow matrixRow = matrixItem.RowCollection[rowNumber];
		if (rowNumber + 1 < 15 && matrixRow.UpperLimit == 999 && matrixRow.UpperLimit > newRange)
		{
			matrixItem.RowCollection.Add(new MatrixRow
			{
				LowerLimit = newRange + 1,
				UpperLimit = 999
			});
		}
		if (newRange == 999)
		{
			int num = matrixItem.RowCollection.Count;
			while (num > rowNumber + 1)
			{
				MatrixRow item = matrixItem.RowCollection[--num];
				matrixItem.RowCollection.Remove(item);
			}
		}
		matrixRow.UpperLimit = newRange;
		if (matrixItem.RowCollection.Count > rowNumber + 1)
		{
			matrixItem.RowCollection[rowNumber + 1].LowerLimit = newRange + 1;
		}
	}

	public static void SetMatrixValue(this MatrixItem matrixItem, int rowNumber, int columnNumber, decimal newValue)
	{
		MatrixRow matrixRow = matrixItem.RowCollection[rowNumber];
		switch (columnNumber)
		{
		case 0:
			matrixRow.Dime = newValue;
			break;
		case 1:
			matrixRow.Nickel = newValue;
			break;
		case 2:
			matrixRow.Quarter = newValue;
			break;
		case 3:
			matrixRow.Half = newValue;
			break;
		default:
			throw new ArgumentOutOfRangeException("Unknown Matrix column");
		}
	}

	public static void ResetMatrix(this MatrixItem matrixItem, int rowNumber)
	{
		foreach (MatrixRow item in matrixItem.RowCollection)
		{
			item.Dime = 0m;
			item.Nickel = 0m;
			item.Quarter = 0m;
			item.Half = 0m;
		}
	}

	public static void Copy(this MatrixItem matrixItem, MatrixItem sourceMatrixItem, EstimateType effectiveStage, EstimateType originalStage)
	{
		Guard.RequireIsNotNull(sourceMatrixItem, "sourceMatrixItem");
		Guard.RequireIsNotNull(matrixItem, "matrixItem");
		matrixItem.ChargeType = sourceMatrixItem.ChargeType;
		matrixItem.IsTaxable = sourceMatrixItem.IsTaxable;
		matrixItem.EffectiveStage = (int)effectiveStage;
		matrixItem.OriginalStage = (int)originalStage;
		matrixItem.RowCollection.Clear();
		foreach (MatrixRow item2 in sourceMatrixItem.RowCollection)
		{
			MatrixRow item = new MatrixRow
			{
				Dime = item2.Dime,
				Half = item2.Half,
				Index = item2.Index,
				LowerLimit = item2.LowerLimit,
				UpperLimit = item2.UpperLimit,
				Nickel = item2.Nickel,
				Quarter = item2.Quarter
			};
			matrixItem.RowCollection.Add(item);
		}
	}
}
