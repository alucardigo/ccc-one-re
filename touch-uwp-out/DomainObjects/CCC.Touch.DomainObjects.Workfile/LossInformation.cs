using System;
using CCC.Touch.DomainObjects.Loss;

namespace CCC.Touch.DomainObjects.Workfile;

public class LossInformation
{
	public long? VehicleLossID { get; set; }

	public string LossLocation { get; set; }

	public LossState LossState { get; set; }

	public DateTime? LossDateTimeUtc { get; set; }

	public DateTime? LossDateTime { get; set; }

	public DateTime? LossReportedDateTime { get; set; }

	public DateTime? LossReportedDateTimeUtc { get; set; }

	public string AdditionalLossInformation { get; set; }

	public CatastropheType CatastropheType { get; set; }

	public string CatastropheDescription { get; set; }

	public LossTypeNode LossType { get; set; }

	public InjuryIndicator? Injuries { get; set; }
}
