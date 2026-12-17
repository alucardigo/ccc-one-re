using CCC.Touch.DomainObjects.Aftermarket;
using CCC.Touch.DomainObjects.Parts;

namespace CCC.Touch.DomainObjects.Shopping;

public class ShoppingPart
{
	public AftermarketPart AftermarketPart { get; private set; }

	public PartSupplier Supplier { get; private set; }

	public ShoppingPartType PartType { get; private set; }

	public bool IsPreferredPart { get; private set; }

	public string Description { get; private set; }

	public bool IsPreferredSupplier { get; private set; }

	public string PartNumber { get; private set; }

	public int? DeliveryDays { get; private set; }

	public int? Quantity { get; private set; }

	public decimal Price { get; private set; }

	public string StatusSerializationDescription { get; private set; }

	public ShoppingPart(PartSupplier supplier, AftermarketPart part, AftermarketPartStatus partStatus)
	{
		AftermarketPart = part;
		Supplier = supplier;
		IsPreferredPart = false;
		IsPreferredSupplier = false;
		Description = partStatus.EstimateDescription;
		PartNumber = part.AmPartNumber;
		DeliveryDays = null;
		Quantity = null;
		Price = part.Price;
		PartType = partStatus.AftermarketPartType.ToShoppingPartType();
		StatusSerializationDescription = partStatus.SerializationDescription;
	}
}
