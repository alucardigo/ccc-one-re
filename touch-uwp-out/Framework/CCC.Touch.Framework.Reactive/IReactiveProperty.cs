namespace CCC.Touch.Framework.Reactive;

public interface IReactiveProperty
{
	object GetValue();
}
public interface IReactiveProperty<T> : IReactiveProperty
{
	new T GetValue();
}
