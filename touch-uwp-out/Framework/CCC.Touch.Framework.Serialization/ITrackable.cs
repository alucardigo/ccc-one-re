using System;

namespace CCC.Touch.Framework.Serialization;

public interface ITrackable
{
	Guid ClientID { get; set; }

	TrackableFlag TrackingFlag { get; set; }
}
