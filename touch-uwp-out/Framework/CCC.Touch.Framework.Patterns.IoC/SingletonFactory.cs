using System;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.Patterns.IoC;

internal class SingletonFactory : ObjectFactoryBase, IDisposable
{
	private readonly Type _registerImplementation;

	private readonly Type _registerType;

	private readonly object _singletonLock = new object();

	private object _currentObj;

	public override Type CreatesType => _registerImplementation;

	public override ObjectFactoryBase MultiInstanceVariant => new MultiInstanceFactory(_registerType, _registerImplementation);

	public override ObjectFactoryBase SingletonVariant => this;

	public void Dispose()
	{
		if (_currentObj != null && _currentObj is IDisposable disposable)
		{
			disposable.Dispose();
		}
	}

	public SingletonFactory(Type registerType, Type registerImplementation)
	{
		if (TypeExtensions.IsAbstract(registerImplementation) || TypeExtensions.IsInterface(registerImplementation))
		{
			throw new RegistrationTypeException(registerImplementation, "SingletonFactory");
		}
		if (!Container.IsValidAssignment(registerType, registerImplementation))
		{
			throw new RegistrationTypeException(registerImplementation, "SingletonFactory");
		}
		_registerType = registerType;
		_registerImplementation = registerImplementation;
	}

	public override ObjectFactoryBase GetCustomObjectLifetimeVariant(IObjectLifetimeProvider lifetimeProvider, string errorString)
	{
		return new CustomObjectLifetimeFactory(_registerType, _registerImplementation, lifetimeProvider, errorString);
	}

	public override ObjectFactoryBase GetFactoryForChildContainer(Container parent)
	{
		GetObject(parent, NamedParameterOverloads.Default, ResolveOptions.Default);
		return this;
	}

	public override object GetObject(Container container, NamedParameterOverloads parameters, ResolveOptions options)
	{
		if (parameters.Count != 0)
		{
			throw new ArgumentException("Cannot specify parameters for singleton types");
		}
		lock (_singletonLock)
		{
			if (_currentObj == null)
			{
				_currentObj = container.ConstructType(_registerImplementation, Constructor, options);
			}
		}
		return _currentObj;
	}
}
