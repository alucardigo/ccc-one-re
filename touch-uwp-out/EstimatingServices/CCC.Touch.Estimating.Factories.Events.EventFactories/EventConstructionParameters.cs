using CCC.Touch.Framework.Patterns.Factory;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Factories.Events.EventFactories;

public class EventConstructionParameters : ConstructionParameters
{
	public IContainer Container { get; private set; }

	public EventConstructionParameters(IContainer container)
	{
		Container = container;
	}
}
