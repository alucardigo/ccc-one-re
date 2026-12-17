namespace CCC.Touch.DomainObjects.Rates;

public class MatrixItem
{
	public PdrChargeType ChargeType { get; set; }

	public int EffectiveStage { get; set; }

	public bool IsTaxable { get; set; }

	public int OriginalStage { get; set; }

	public MatrixRowCollection RowCollection { get; private set; }

	public MatrixItem()
	{
		RowCollection = new MatrixRowCollection();
	}
}
