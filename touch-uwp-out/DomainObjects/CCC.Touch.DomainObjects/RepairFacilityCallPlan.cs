namespace CCC.Touch.DomainObjects;

public class RepairFacilityCallPlan
{
	public int? ID { get; set; }

	public string Name { get; set; }

	public bool IsDefault { get; set; }

	public override bool Equals(object obj)
	{
		if (!(obj is RepairFacilityCallPlan repairFacilityCallPlan))
		{
			return false;
		}
		return ID == repairFacilityCallPlan.ID;
	}

	public override int GetHashCode()
	{
		return ID.GetHashCode();
	}
}
