using CCC.Touch.DomainObjects.Aftermarket;
using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Shopping;

public sealed class AroShoppingPart : ShoppingPartBase, IStatusSerializationDescription
{
	public AftermarketPart AftermarketPart { get; private set; }

	public string StatusSerializationDescription { get; private set; }

	public AroShoppingPart(PartSupplier supplier, AftermarketPart part, AftermarketPartStatus partStatus)
		: base(supplier)
	{
		Guard.RequireIsNotNull(part, "part");
		AftermarketPart = part;
		Description = partStatus.EstimateDescription;
		if (partStatus.Id == 1)
		{
			Description = "CAPA";
		}
		IsPreferredPart = false;
		IsPreferredSupplier = false;
		PartNumber = part.AmPartNumber;
		DeliveryDays = null;
		Quantity = null;
		Price = part.Price;
		PartType = partStatus.AftermarketPartType.ToShoppingPartType();
		StatusSerializationDescription = partStatus.SerializationDescription;
	}
}
