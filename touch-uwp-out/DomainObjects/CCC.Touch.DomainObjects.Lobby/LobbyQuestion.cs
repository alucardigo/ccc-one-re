using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Lobby;

public sealed class LobbyQuestion
{
	public int? ParentId { get; set; }

	public LobbyQuestionType Type { get; set; }

	public Dictionary<string, string> LocalizedQuestionText { get; set; }

	public bool IsRequired { get; set; }

	public bool IsEditable { get; set; }

	public string ErrorMessage { get; set; }

	public string[] Answers { get; set; }

	public LobbyQuestion[] ChildQuestions { get; set; }
}
