using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.APD.Estimating.DomainObjects;

public sealed class MotorChapterData : MotorChapter
{
	[DataMember(Name = "g")]
	public readonly List<MotorGroup> Groups = new List<MotorGroup>();

	[DataMember(Name = "sg")]
	public readonly List<MotorSubGroup> SubGroups = new List<MotorSubGroup>();

	[DataMember(Name = "p")]
	public readonly List<MotorPart> Parts = new List<MotorPart>();

	[DataMember(Name = "o")]
	public readonly List<MotorOperation> Operations = new List<MotorOperation>();

	[DataMember(Name = "ve")]
	public readonly List<MotorVehicle> Vehicles = new List<MotorVehicle>();

	[DataMember(Name = "cva")]
	public readonly List<MotorCva> CvaList = new List<MotorCva>();

	[DataMember(Name = "pp")]
	public readonly List<MotorPPage> PPages = new List<MotorPPage>();

	[DataMember(Name = "f")]
	public readonly List<MotorPartNote> FootNotes = new List<MotorPartNote>();

	[DataMember(Name = "ol")]
	public readonly List<MotorOverlap> OverlapList = new List<MotorOverlap>();

	[DataMember(Name = "pm")]
	public readonly List<MotorPanelOverlapMatrix> PanelOverlapMatrix = new List<MotorPanelOverlapMatrix>();

	[DataMember(Name = "ro")]
	public readonly List<MotorRacedOperation> RacedOperations = new List<MotorRacedOperation>();

	[DataMember(Name = "rn")]
	public readonly List<MotorRacedOperationNote> RacedOperationNotes = new List<MotorRacedOperationNote>();

	[DataMember(Name = "rm")]
	public int? RepairMethodCount;

	[DataMember(Name = "rmm")]
	public Dictionary<string, int?> RepairMethodCountMap = new Dictionary<string, int?>();
}
