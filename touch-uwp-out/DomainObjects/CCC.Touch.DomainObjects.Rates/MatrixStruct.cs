namespace CCC.Touch.DomainObjects.Rates;

public class MatrixStruct
{
	public string Code { get; set; }

	public string Description { get; set; }

	public MatrixHistoryCollection History { get; set; }

	public MatrixStruct()
	{
		History = new MatrixHistoryCollection();
	}
}
