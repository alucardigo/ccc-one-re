using System;

namespace CCC.Touch.Framework.Diagnostics;

public interface IExceptionRoutingStrategy
{
	bool IsServerTraceRequired(Exception e);
}
