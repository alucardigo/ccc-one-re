using System.Linq;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Estimating.Utility;

public static class EstimateLinePdrExtensions
{
	public static decimal CalculateTotal(this EstimateLinePdr pdr, MatrixItem matrixItem)
	{
		Guard.RequireIsNotNull(pdr, "pdr");
		decimal result = 0m;
		if (pdr.NickelDents > 0)
		{
			MatrixRow matrixRow = matrixItem.RowCollection.FirstOrDefault((MatrixRow x) => pdr.NickelDents > 0 && pdr.NickelDents >= x.LowerLimit && pdr.NickelDents <= x.UpperLimit);
			if (matrixRow != null)
			{
				result += matrixRow.Nickel;
			}
		}
		if (pdr.DimeDents > 0)
		{
			MatrixRow matrixRow2 = matrixItem.RowCollection.FirstOrDefault((MatrixRow x) => pdr.DimeDents > 0 && pdr.DimeDents >= x.LowerLimit && pdr.DimeDents <= x.UpperLimit);
			if (matrixRow2 != null)
			{
				result += matrixRow2.Dime;
			}
		}
		if (pdr.QuarterDents > 0)
		{
			MatrixRow matrixRow3 = matrixItem.RowCollection.FirstOrDefault((MatrixRow x) => pdr.QuarterDents > 0 && pdr.QuarterDents >= x.LowerLimit && pdr.QuarterDents <= x.UpperLimit);
			if (matrixRow3 != null)
			{
				result += matrixRow3.Quarter;
			}
		}
		if (pdr.HalfDents > 0)
		{
			MatrixRow matrixRow4 = matrixItem.RowCollection.FirstOrDefault((MatrixRow x) => pdr.HalfDents > 0 && pdr.HalfDents >= x.LowerLimit && pdr.HalfDents <= x.UpperLimit);
			if (matrixRow4 != null)
			{
				result += matrixRow4.Half;
			}
		}
		return result;
	}
}
