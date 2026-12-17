using System.Diagnostics.Tracing;

namespace CCC.Touch.Framework.Diagnostics.Tracing;

internal sealed class TracerEventSource : EventSource
{
	public static readonly TracerEventSource Instance = new TracerEventSource();

	[Event(6, Level = EventLevel.Critical)]
	public void Critical(string message)
	{
		WriteEvent(6, message);
	}

	[Event(5, Level = EventLevel.Error)]
	public void ClientOnlyError(string message)
	{
		WriteEvent(5, message);
	}

	[Event(4, Level = EventLevel.Error)]
	public void Error(string message)
	{
		WriteEvent(4, message);
	}

	[Event(2, Level = EventLevel.Informational)]
	public void Info(string message)
	{
		WriteEvent(2, message);
	}

	[Event(1, Level = EventLevel.Verbose)]
	public void Verbose(string message)
	{
		WriteEvent(1, message);
	}

	[Event(3, Level = EventLevel.Warning)]
	public void Warn(string message)
	{
		WriteEvent(3, message);
	}
}
