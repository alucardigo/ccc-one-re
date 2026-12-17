namespace CCC.Touch.DomainObjects.Rates;

public class RateHistory
{
	public RateHistoryType Type { get; set; }

	public RateCollection Rates { get; set; }

	public UpdRateItem UpdRate { get; set; }

	public RpdRateItem RpdRate { get; set; }

	public RateHistory()
	{
		Rates = new RateCollection();
		UpdRate = new UpdRateItem();
		RpdRate = new RpdRateItem();
	}
}
