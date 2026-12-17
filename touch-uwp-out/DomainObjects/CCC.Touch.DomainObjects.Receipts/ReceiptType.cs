using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Receipts;

public class ReceiptType : ConfigurableListBase, IKeyable<int>, IActive
{
	public int Key
	{
		get
		{
			Guard.RequireIsNotNull(Id, "ID");
			return Id.Value;
		}
	}

	public bool IsDepositable { get; set; }

	public bool IsAdjustment { get; set; }

	public decimal? AdjustmentLimit { get; set; }
}
