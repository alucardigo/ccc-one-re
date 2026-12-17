using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.WorkerTask;

public sealed class WorkerTaskType : ConfigurableListBase, IKeyable<int>
{
	public const int VehicleInTypeDefinitionId = 1;

	public const int RepairStartedTypeDefinitionId = 2;

	public const int RepairCompletedTypeDefinitionId = 3;

	public const int VehicleOutTypeDefinitionId = 4;

	public const int MiscellaneousTypeDefinitionId = 10;

	public const int EstimateAppointmentTypeDefinitionId = 13;

	public const int RepairAppointmentTypeDefinitionId = 19;

	private string _name;

	public override string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.RequireIsNotNull(value, "value");
			string name = value.SafeTrim();
			_name = name;
		}
	}

	public int DefinitionId { get; set; }

	public bool DisplayOnCalendar { get; set; }

	public bool IsProduction { get; set; }

	public bool IsSingleton { get; set; }

	[IgnoreDataMember]
	public bool IsAppointment
	{
		get
		{
			if (DefinitionId != 13)
			{
				return DefinitionId == 19;
			}
			return true;
		}
	}

	[IgnoreDataMember]
	public bool IsMilestone
	{
		get
		{
			if (DefinitionId != 1 && DefinitionId != 2 && DefinitionId != 3)
			{
				return DefinitionId == 4;
			}
			return true;
		}
	}

	[IgnoreDataMember]
	public int Key
	{
		get
		{
			Guard.RequireIsNotNull(Id, "ID");
			return Id.Value;
		}
	}
}
