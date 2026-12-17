using System;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.Patterns.IoC;

internal class CustomObjectLifetimeFactory : ObjectFactoryBase, IDisposable
{
	private readonly IObjectLifetimeProvider _lifetimeProvider;

	private readonly Type _registerImplementation;

	private readonly Type _registerType;

	private readonly object _singletonLock = new object();

	public override Type CreatesType => _registerImplementation;

	public override ObjectFactoryBase MultiInstanceVariant
	{
		get
		{
			_lifetimeProvider.ReleaseObject();
			return new MultiInstanceFactory(_registerType, _registerImplementation);
		}
	}

	public override ObjectFactoryBase SingletonVariant
	{
		get
		{
			_lifetimeProvider.ReleaseObject();
			return new SingletonFactory(_registerType, _registerImplementation);
		}
	}

	public void Dispose()
	{
		_lifetimeProvider.ReleaseObject();
	}

	public CustomObjectLifetimeFactory(Type registerType, Type registerImplementation, IObjectLifetimeProvider lifetimeProvider, string errorMessage)
	{
		if (lifetimeProvider == null)
		{
			throw new ArgumentNullException("lifetimeProvider", "lifetimeProvider is null.");
		}
		if (!Container.IsValidAssignment(registerType, registerImplementation))
		{
			throw new RegistrationTypeException(registerImplementation, "SingletonFactory");
		}
		if (TypeExtensions.IsAbstract(registerImplementation) || TypeExtensions.IsInterface(registerImplementation))
		{
			throw new RegistrationTypeException(registerImplementation, errorMessage);
		}
		_registerType = registerType;
		_registerImplementation = registerImplementation;
		_lifetimeProvider = lifetimeProvider;
	}

	public override ObjectFactoryBase GetCustomObjectLifetimeVariant(IObjectLifetimeProvider lifetimeProvider, string errorString)
	{
		_lifetimeProvider.ReleaseObject();
		return new CustomObjectLifetimeFactory(_registerType, _registerImplementation, lifetimeProvider, errorString);
	}

	public override ObjectFactoryBase GetFactoryForChildContainer(Container parent)
	{
		GetObject(parent, NamedParameterOverloads.Default, ResolveOptions.Default);
		return this;
	}

	public override object GetObject(Container container, NamedParameterOverloads parameters, ResolveOptions options)
	{
		object obj;
		lock (_singletonLock)
		{
			obj = _lifetimeProvider.GetObject();
			if (obj == null)
			{
				obj = container.ConstructType(_registerImplementation, Constructor, options);
				_lifetimeProvider.SetObject(obj);
			}
		}
		return obj;
	}
}
