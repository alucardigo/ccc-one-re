namespace CCC.Touch.DomainObjects.Rates;

public static class MatrixItemExtensions
{
	public static LastMatrixItem ToLastMarixItem(this MatrixItem matrixItem)
	{
		LastMatrixItem lastMatrixItem = new LastMatrixItem();
		lastMatrixItem.ChargeType = matrixItem.ChargeType;
		lastMatrixItem.EffectiveStage = matrixItem.EffectiveStage;
		lastMatrixItem.IsTaxable = matrixItem.IsTaxable;
		lastMatrixItem.OriginalStage = matrixItem.OriginalStage;
		lastMatrixItem.RowCollection.AddRange(matrixItem.RowCollection);
		return lastMatrixItem;
	}
}
