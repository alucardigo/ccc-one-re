using System;

namespace CCC.Touch.Estimating.Services;

public interface ITimingEvent : IDisposable
{
	bool IsCancelled { get; set; }

	IDisposable Suspend();

	void AppendParameter(string name, object value);
}
