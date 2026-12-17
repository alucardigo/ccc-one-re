namespace CCC.Touch.DomainObjects;

public sealed class TireSizeRange
{
	public int MaximumSize { get; set; }

	public int MinimumSize { get; set; }

	public TireSizeRange(int minimumSize, int maxmimumSize)
	{
		MinimumSize = minimumSize;
		MaximumSize = maxmimumSize;
	}
}
