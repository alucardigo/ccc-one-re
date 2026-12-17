namespace CCC.Touch.DomainObjects;

public sealed class AssignmentNote
{
	public string FileExtension { get; set; }

	public string FileName { get; set; }

	public byte[] NoteText { get; set; }
}
