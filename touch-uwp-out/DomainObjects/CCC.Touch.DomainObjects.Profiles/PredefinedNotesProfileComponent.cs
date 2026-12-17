namespace CCC.Touch.DomainObjects.Profiles;

public sealed class PredefinedNotesProfileComponent
{
	public PredefinedNoteProfileElementCollection PredefinedNotes { get; set; }

	public PredefinedNotesProfileComponent()
	{
		PredefinedNotes = new PredefinedNoteProfileElementCollection();
	}
}
