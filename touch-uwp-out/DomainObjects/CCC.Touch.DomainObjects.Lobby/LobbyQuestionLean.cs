using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Lobby;

public sealed class LobbyQuestionLean
{
	public bool IsEnabled { get; set; }

	public bool IsQuestionTextOverriden { get; set; }

	public Dictionary<string, string> LocalizedQuestionText { get; set; }

	public LobbyQuestionLean()
	{
		LocalizedQuestionText = new Dictionary<string, string>();
	}
}
