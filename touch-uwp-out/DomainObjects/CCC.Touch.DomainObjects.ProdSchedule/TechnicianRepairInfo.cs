namespace CCC.Touch.DomainObjects.ProdSchedule;

public class TechnicianRepairInfo
{
	private int _abstractWorkerID;

	private string _displayName;

	private decimal _assignedHours;

	private decimal _clockedHours;

	public int AbstractWorkerID
	{
		get
		{
			return _abstractWorkerID;
		}
		set
		{
			_abstractWorkerID = value;
		}
	}

	public string DisplayName
	{
		get
		{
			return _displayName;
		}
		set
		{
			_displayName = value;
		}
	}

	public decimal AssignedHours
	{
		get
		{
			return _assignedHours;
		}
		set
		{
			_assignedHours = value;
		}
	}

	public decimal ClockedHours
	{
		get
		{
			return _clockedHours;
		}
		set
		{
			_clockedHours = value;
		}
	}
}
