using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Shopping;

public sealed class RpsShoppingPart : ShoppingPartBase
{
	public RpsPart RpsPart { get; private set; }

	public PartSupplier RpsSupplier { get; private set; }

	public string StatusSerializationDescription { get; private set; }

	public RpsShoppingPart(PartSupplier rpsSupplier, RpsPart rpsPart)
		: base(rpsSupplier)
	{
		Guard.RequireIsNotNull(rpsPart, "rpsPart");
		RpsPart = rpsPart;
		Guard.RequireIsNotNull(rpsPart, "rpsSupplier");
		RpsSupplier = rpsSupplier;
		IsPreferredPart = false;
		IsPreferredSupplier = false;
		Description = string.Format("{0} {1}", new object[2] { rpsPart.Description, rpsPart.Description2 }).Trim();
		PartNumber = rpsPart.StockNumber;
		DeliveryDays = null;
		Quantity = null;
		Price = rpsPart.Price;
		PartType = ShoppingPartType.Recycled;
		StatusSerializationDescription = null;
	}
}
