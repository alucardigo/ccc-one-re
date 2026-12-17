namespace CCC.Touch.DomainObjects.Workfile.Items;

public class WorkfileInformation : WorkfileItemBase
{
	public WorkfileInformationType InformationType { get; set; }

	public WorkfileInformation()
		: base(WorkfileItemType.Information)
	{
	}
}
