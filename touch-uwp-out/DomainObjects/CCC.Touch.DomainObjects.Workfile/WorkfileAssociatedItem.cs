using System;

namespace CCC.Touch.DomainObjects.Workfile;

public class WorkfileAssociatedItem<T>
{
	public Guid WorkfileId { get; set; }

	public T AssociatedItem { get; set; }
}
