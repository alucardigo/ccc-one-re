namespace CCC.Touch.DomainObjects.Estimating;

public class PromptInfo
{
	public string Description { get; set; }

	public short YearBegin { get; set; }

	public short YearEnd { get; set; }

	public decimal LaborHours { get; set; }

	public decimal PaintHours { get; set; }

	public int Index { get; set; }

	public decimal Price { get; set; }

	public char LocationID { get; set; }
}
