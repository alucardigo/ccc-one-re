using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Shopping;

public abstract class ShoppingPartBase
{
	public PartSupplier Supplier { get; private set; }

	public string DealerName
	{
		get
		{
			if (string.IsNullOrEmpty(Supplier.SupplierName))
			{
				return Supplier.SupplierName;
			}
			int num = Supplier.SupplierName.IndexOf("-");
			if (num > 0)
			{
				return Supplier.SupplierName.SafeSubstring(0, num);
			}
			return Supplier.SupplierName;
		}
	}

	public virtual ShoppingPartType PartType { get; protected set; }

	public virtual bool IsPreferredPart { get; protected set; }

	public virtual string Description { get; protected set; }

	public virtual bool IsPreferredSupplier { get; protected set; }

	public virtual string PartNumber { get; protected set; }

	public virtual int? DeliveryDays { get; protected set; }

	public virtual int? Quantity { get; protected set; }

	public virtual decimal Price { get; protected set; }

	protected ShoppingPartBase(PartSupplier supplier)
	{
		Guard.RequireIsNotNull(supplier, "supplier");
		Supplier = supplier;
	}
}
