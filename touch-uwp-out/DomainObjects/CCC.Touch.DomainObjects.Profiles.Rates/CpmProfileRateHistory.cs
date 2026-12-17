namespace CCC.Touch.DomainObjects.Profiles.Rates;

public class CpmProfileRateHistory
{
	public int RateHistoryId { get; set; }

	public int? UpdRateItemId { get; set; }

	public int? RpdRateItemId { get; set; }

	public byte? RateHistoryTypeId { get; set; }

	public int? UpdStage { get; set; }
}
