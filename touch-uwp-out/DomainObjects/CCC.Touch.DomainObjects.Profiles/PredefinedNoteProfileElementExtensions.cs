namespace CCC.Touch.DomainObjects.Profiles;

public static class PredefinedNoteProfileElementExtensions
{
	public static string PredefinedNoteCleaned(this PredefinedNoteProfileElement component)
	{
		return component.PredefinedNoteRaw.Replace("\n", " ").Replace("\r", " ");
	}
}
