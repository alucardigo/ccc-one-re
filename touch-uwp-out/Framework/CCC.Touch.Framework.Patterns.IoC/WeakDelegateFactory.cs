using System;
using System.Reflection;

namespace CCC.Touch.Framework.Patterns.IoC;

internal class WeakDelegateFactory : ObjectFactoryBase
{
	private readonly WeakReference _factory;

	private readonly Type _registerType;

	public override bool AssumeConstruction => true;

	public override Type CreatesType => _registerType;

	public override ObjectFactoryBase StrongReferenceVariant
	{
		get
		{
			if (!(_factory.Target is Func<Container, NamedParameterOverloads, object> factory))
			{
				throw new WeakReferenceException(_registerType);
			}
			return new DelegateFactory(_registerType, factory);
		}
	}

	public override ObjectFactoryBase WeakReferenceVariant => this;

	public WeakDelegateFactory(Type registerType, Func<Container, NamedParameterOverloads, object> factory)
	{
		if (factory == null)
		{
			throw new ArgumentNullException("factory");
		}
		_factory = new WeakReference(factory);
		_registerType = registerType;
	}

	public override object GetObject(Container container, NamedParameterOverloads parameters, ResolveOptions options)
	{
		if (!(_factory.Target is Func<Container, NamedParameterOverloads, object> func))
		{
			throw new WeakReferenceException(_registerType);
		}
		try
		{
			return func(container, parameters);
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
