namespace CCC.Touch.DomainObjects.Rules;

public sealed class LaborRules
{
	public bool AutoDrill { get; set; }

	public LaborRules()
	{
		AutoDrill = true;
	}

	public LaborRules Clone()
	{
		return (LaborRules)MemberwiseClone();
	}
}
