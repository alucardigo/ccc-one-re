using System;
using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Worker;

[DataContract(Name = "wh")]
public sealed class WorkerHeaderData
{
	public class NameComparer : IComparer<WorkerHeaderData>
	{
		public int Compare(WorkerHeaderData ex, WorkerHeaderData ey)
		{
			if (ex == null && ey == null)
			{
				return 0;
			}
			if (ex == null)
			{
				return -1;
			}
			if (ey == null)
			{
				return 1;
			}
			return string.Compare(ex.DisplayName, ey.DisplayName, StringComparison.CurrentCultureIgnoreCase);
		}
	}

	[DataMember(Name = "id")]
	public int Id { get; set; }

	[DataMember(Name = "d")]
	public string DisplayName { get; set; }

	[DataMember(Name = "w")]
	public WagePayType WagePayType { get; set; }
}
