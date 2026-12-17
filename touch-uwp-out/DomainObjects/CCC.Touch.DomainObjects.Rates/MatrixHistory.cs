namespace CCC.Touch.DomainObjects.Rates;

public class MatrixHistory
{
	public PanelType PanelType { get; set; }

	public MatrixCollection Matrices { get; set; }

	public MatrixUpdRateItem UpdMatrix { get; set; }

	public MatrixRpdRateItem RpdMatrix { get; set; }

	public OriginalMatrixItem OriginalMatrix { get; set; }

	public LastMatrixItem LastMatrix { get; set; }
}
