namespace CCC.Touch.DomainObjects.Estimating;

public class RepairMethodBookmark
{
	public BookmarkNotes Notes { get; set; }

	public short? GroupId { get; set; }

	public short? SubGroupId { get; set; }

	public short? PartId { get; set; }

	public long BookmarkId { get; set; }

	public string RepairContent { get; set; }

	public long RepairMethodUID { get; set; }

	public RepairMethodBookmark()
	{
		Notes = new BookmarkNotes();
	}
}
