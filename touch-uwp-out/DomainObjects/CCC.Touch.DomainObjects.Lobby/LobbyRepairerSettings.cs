namespace CCC.Touch.DomainObjects.Lobby;

public sealed class LobbyRepairerSettings
{
	public bool IsSpanishEnabled { get; set; }

	public int HomeViewImageId { get; set; }

	public LogoDisplayType LogoDisplay { get; set; }

	public LobbyQuestionLean ReferralQuestion { get; set; }

	public LobbyQuestionLean RepairIntentQuestion { get; set; }

	public LobbyQuestionLean RentalIntentQuestion { get; set; }

	public LobbyQuestionLean EstimateQuestion { get; set; }

	public LobbyQuestionLean EstimateInsuranceQuestion { get; set; }

	public LobbyQuestionLean EstimateRepairQuestion { get; set; }

	public LobbyQuestionLean ConcernsQuestion { get; set; }

	public LobbyQuestionLean ClaimAssistanceQuestion { get; set; }
}
