using System;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class UpsertClientFeatureRequest
{
	public int RepairFacilityId { get; set; }

	public Guid ClientFeatureId { get; set; }

	public bool IsEnabled { get; set; }
}
