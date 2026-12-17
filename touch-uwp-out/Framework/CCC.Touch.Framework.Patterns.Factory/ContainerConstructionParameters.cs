using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Framework.Patterns.Factory;

public class ContainerConstructionParameters : ConstructionParameters
{
	public IContainer Container { get; private set; }

	public ContainerConstructionParameters(IContainer container)
	{
		Container = container;
	}
}
