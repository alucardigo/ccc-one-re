using System;

namespace CCC.Touch.Framework.Serialization;

public interface ITrackableManager<TTrackType> : IDisposable
{
	void TrackItem(Guid trackable, TTrackType item);

	void ReleaseItem(Guid trackable);

	void Clear();

	TTrackType GetItem(Guid trackable);
}
