using System;
using System.Reflection;

namespace CCC.Touch.Framework.Patterns.IoC;

internal class DelegateFactory : ObjectFactoryBase
{
	private readonly Func<Container, NamedParameterOverloads, object> _factory;

	private readonly Type _registerType;

	public override bool AssumeConstruction => true;

	public override Type CreatesType => _registerType;

	public override ObjectFactoryBase StrongReferenceVariant => this;

	public override ObjectFactoryBase WeakReferenceVariant => new WeakDelegateFactory(_registerType, _factory);

	public DelegateFactory(Type registerType, Func<Container, NamedParameterOverloads, object> factory)
	{
		if (factory == null)
		{
			throw new ArgumentNullException("factory");
		}
		_factory = factory;
		_registerType = registerType;
	}

	public override object GetObject(Container container, NamedParameterOverloads parameters, ResolveOptions options)
	{
		try
		{
			return _factory(container, parameters);
		}
		catch (Exception innerException)
		{
			throw new ResolutionException(_registerType, innerException);
		}
	}

	public override void SetConstructor(ConstructorInfo constructor)
	{
		throw new ConstructorResolutionException("Constructor selection is not possible for delegate factory registrations");
	}
}
