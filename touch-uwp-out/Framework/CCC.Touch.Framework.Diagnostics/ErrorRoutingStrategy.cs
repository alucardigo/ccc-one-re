using System;
using System.Collections.Generic;
using System.Linq;

namespace CCC.Touch.Framework.Diagnostics;

public static class ErrorRoutingStrategy
{
	private static readonly List<IExceptionRoutingStrategy> _strategies = new List<IExceptionRoutingStrategy>();

	public static void Register(IExceptionRoutingStrategy strategy)
	{
		_strategies.Add(strategy);
	}

	internal static bool IsServerTraceRequired(Exception ex)
	{
		return _strategies.All((IExceptionRoutingStrategy strat) => strat.IsServerTraceRequired(ex));
	}
}
