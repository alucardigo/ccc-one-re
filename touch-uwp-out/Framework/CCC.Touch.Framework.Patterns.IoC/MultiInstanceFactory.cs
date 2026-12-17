using System;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.Patterns.IoC;

internal class MultiInstanceFactory : ObjectFactoryBase
{
	private readonly Type _registerImplementation;

	private readonly Type _registerType;

	public override Type CreatesType => _registerImplementation;

	public override ObjectFactoryBase MultiInstanceVariant => this;

	public override ObjectFactoryBase SingletonVariant => new SingletonFactory(_registerType, _registerImplementation);

	public MultiInstanceFactory(Type registerType, Type registerImplementation)
	{
		if (TypeExtensions.IsAbstract(registerImplementation) || TypeExtensions.IsInterface(registerImplementation))
		{
			throw new RegistrationTypeException(registerImplementation, "MultiInstanceFactory");
		}
		if (!Container.IsValidAssignment(registerType, registerImplementation))
		{
			throw new RegistrationTypeException(registerImplementation, "MultiInstanceFactory");
		}
		_registerType = registerType;
		_registerImplementation = registerImplementation;
	}

	public override ObjectFactoryBase GetCustomObjectLifetimeVariant(IObjectLifetimeProvider lifetimeProvider, string errorString)
	{
		return new CustomObjectLifetimeFactory(_registerType, _registerImplementation, lifetimeProvider, errorString);
	}

	public override object GetObject(Container container, NamedParameterOverloads parameters, ResolveOptions options)
	{
		try
		{
			return container.ConstructType(_registerImplementation, Constructor, parameters, options);
		}
		catch (ResolutionException innerException)
		{
			throw new ResolutionException(_registerType, innerException);
		}
	}
}
