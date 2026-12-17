using CCC.Touch.Framework.Diagnostics.Tracing;

namespace CCC.Touch.Framework.Patterns.IoC;

public abstract class Module : IModule
{
	public virtual string Name => GetType().Name;

	public void Load(IContainer container)
	{
		Tracer.Info("Loading Module {0}.", Name);
		OnLoad(container);
	}

	public void Unload(IContainer container)
	{
		Tracer.Info("Unloading Module {0}.", Name);
		OnUnload(container);
	}

	protected abstract void OnLoad(IContainer container);

	protected abstract void OnUnload(IContainer container);
}
