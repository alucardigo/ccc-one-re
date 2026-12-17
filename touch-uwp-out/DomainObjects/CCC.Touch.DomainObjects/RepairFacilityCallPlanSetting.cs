namespace CCC.Touch.DomainObjects;

public sealed class RepairFacilityCallPlanSetting
{
	public int Id { get; set; }

	public string Name { get; set; }

	public bool IsDefault { get; set; }

	public short? MondayCallTimeMinutes { get; set; }

	public short? TuesdayCallTimeMinutes { get; set; }

	public short? WednesdayCallTimeMinutes { get; set; }

	public short? ThursdayCallTimeMinutes { get; set; }

	public short? FridayCallTimeMinutes { get; set; }

	public short? SaturdayCallTimeMinutes { get; set; }

	public short? SundayCallTimeMinutes { get; set; }
}
