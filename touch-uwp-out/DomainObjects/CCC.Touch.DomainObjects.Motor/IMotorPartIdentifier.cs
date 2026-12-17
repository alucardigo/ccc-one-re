namespace CCC.Touch.DomainObjects.Motor;

public interface IMotorPartIdentifier
{
	int? PncNumber { get; }

	string LocationId { get; }

	string PositionId { get; }

	short ComponentId { get; }

	short? AttachmentId { get; }
}
