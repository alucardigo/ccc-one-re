using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public sealed class WorkfilePartItems : List<WorkfilePart>
{
	public WorkfilePart Find(long workfileItemId)
	{
		return Find((WorkfilePart x) => x.WorkfileItemId == workfileItemId);
	}

	public WorkfilePart FindByPartInformation(string partNumber, string partDescription, decimal unitListPrice)
	{
		return Find((WorkfilePart x) => x.PartNumber == partNumber && x.ItemDescription == partDescription && x.ListUnitAmount == unitListPrice);
	}

	public bool TryFindByPartInformation(string partNumber, string partDescription, decimal unitListPrice, out WorkfilePart workfilePart)
	{
		workfilePart = FindByPartInformation(partNumber, partDescription, unitListPrice);
		return workfilePart != null;
	}
}
