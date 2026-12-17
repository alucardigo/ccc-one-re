namespace CCC.Touch.DomainObjects.Rates;

public class MatrixRow
{
	public int LowerLimit { get; set; }

	public int UpperLimit { get; set; }

	public decimal Nickel { get; set; }

	public decimal Dime { get; set; }

	public decimal Quarter { get; set; }

	public decimal Half { get; set; }

	public int Index { get; set; }
}
