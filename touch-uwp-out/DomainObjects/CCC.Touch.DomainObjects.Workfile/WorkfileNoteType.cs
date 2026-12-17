using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Workfile;

public class WorkfileNoteType : ConfigurableListBase, IKeyable<int>
{
	public int Key
	{
		get
		{
			Guard.RequireIsNotNull(Id, "ID");
			return Id.Value;
		}
	}

	public WorkfileNoteCategoryType CategoryType { get; set; }

	public bool IsPublic { get; set; }

	public bool PrintOnFinalBill { get; set; }
}
