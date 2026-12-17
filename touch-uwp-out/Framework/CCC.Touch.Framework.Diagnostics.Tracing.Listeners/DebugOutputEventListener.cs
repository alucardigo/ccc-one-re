using System;
using System.Diagnostics.Tracing;

namespace CCC.Touch.Framework.Diagnostics.Tracing.Listeners;

public class DebugOutputEventListener : EventListener
{
	private const string Format = "{0} {1:yyyy-MM-dd HH\\:mm\\:ss\\:ffff} {2}";

	protected override void OnEventWritten(EventWrittenEventArgs e)
	{
		string.Format("{0} {1:yyyy-MM-dd HH\\:mm\\:ss\\:ffff} {2}", new object[3]
		{
			e.Level,
			DateTime.Now,
			e.Payload[0]
		});
	}
}
