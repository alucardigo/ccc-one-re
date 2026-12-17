using System;
using System.Linq.Expressions;
using System.Reflection;

namespace CCC.Touch.Framework.Patterns.IoC;

public sealed class RegisterOptions
{
	private readonly Container _container;

	private readonly TypeRegistration _registration;

	public static RegisterOptions ToCustomLifetimeManager(RegisterOptions instance, IObjectLifetimeProvider lifetimeProvider, string errorString)
	{
		if (instance == null)
		{
			throw new ArgumentNullException("instance", "instance is null.");
		}
		if (lifetimeProvider == null)
		{
			throw new ArgumentNullException("lifetimeProvider", "lifetimeProvider is null.");
		}
		if (string.IsNullOrEmpty(errorString))
		{
			throw new ArgumentException("errorString is null or empty.", "errorString");
		}
		ObjectFactoryBase currentFactory = instance._container.GetCurrentFactory(instance._registration);
		if (currentFactory == null)
		{
			throw new RegistrationException(instance._registration.Type, errorString);
		}
		return instance._container.AddUpdateRegistration(instance._registration, currentFactory.GetCustomObjectLifetimeVariant(lifetimeProvider, errorString));
	}

	public RegisterOptions(Container container, TypeRegistration registration)
	{
		_container = container;
		_registration = registration;
	}

	public RegisterOptions AsMultiInstance()
	{
		ObjectFactoryBase currentFactory = _container.GetCurrentFactory(_registration);
		if (currentFactory == null)
		{
			throw new RegistrationException(_registration.Type, "multi-instance");
		}
		return _container.AddUpdateRegistration(_registration, currentFactory.MultiInstanceVariant);
	}

	public RegisterOptions AsSingleton()
	{
		ObjectFactoryBase currentFactory = _container.GetCurrentFactory(_registration);
		if (currentFactory == null)
		{
			throw new RegistrationException(_registration.Type, "singleton");
		}
		return _container.AddUpdateRegistration(_registration, currentFactory.SingletonVariant);
	}

	public RegisterOptions UsingConstructor<RegisterType>(Expression<Func<RegisterType>> constructor)
	{
		ConstructorInfo constructor2 = (((constructor ?? throw new ConstructorResolutionException(typeof(RegisterType))).Body as NewExpression) ?? throw new ConstructorResolutionException(typeof(RegisterType))).Constructor;
		if ((object)constructor2 == null)
		{
			throw new ConstructorResolutionException(typeof(RegisterType));
		}
		(_container.GetCurrentFactory(_registration) ?? throw new ConstructorResolutionException(typeof(RegisterType))).SetConstructor(constructor2);
		return this;
	}

	public RegisterOptions WithStrongReference()
	{
		ObjectFactoryBase currentFactory = _container.GetCurrentFactory(_registration);
		if (currentFactory == null)
		{
			throw new RegistrationException(_registration.Type, "strong reference");
		}
		return _container.AddUpdateRegistration(_registration, currentFactory.StrongReferenceVariant);
	}

	public RegisterOptions WithWeakReference()
	{
		ObjectFactoryBase currentFactory = _container.GetCurrentFactory(_registration);
		if (currentFactory == null)
		{
			throw new RegistrationException(_registration.Type, "weak reference");
		}
		return _container.AddUpdateRegistration(_registration, currentFactory.WeakReferenceVariant);
	}
}
