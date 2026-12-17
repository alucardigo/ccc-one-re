namespace CCC.Touch.Framework.Patterns.IoC;

public interface IModule
{
	string Name { get; }

	void Load(IContainer container);

	void Unload(IContainer container);
}
