using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.WorkerTask;

public sealed class WorkerTaskTypeCollection : ReferenceDataComponentDictionaryBase<int, WorkerTaskType>
{
	public WorkerTaskTypeCollection()
	{
	}

	public WorkerTaskTypeCollection(IEnumerable<WorkerTaskType> list, DateTime modifiedDateTime)
		: base(list, modifiedDateTime)
	{
	}
}
