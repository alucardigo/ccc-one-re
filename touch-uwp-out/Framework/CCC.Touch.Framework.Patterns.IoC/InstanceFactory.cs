using System;
using System.Reflection;

namespace CCC.Touch.Framework.Patterns.IoC;

internal class InstanceFactory : ObjectFactoryBase, IDisposable
{
	private readonly object _instance;

	private readonly Type _registerImplementation;

	private readonly Type _registerType;

	public override bool AssumeConstruction => true;

	public override Type CreatesType => _registerImplementation;

	public override ObjectFactoryBase MultiInstanceVariant => new MultiInstanceFactory(_registerType, _registerImplementation);

	public override ObjectFactoryBase StrongReferenceVariant => this;

	public override ObjectFactoryBase WeakReferenceVariant => new WeakInstanceFactory(_registerType, _registerImplementation, _instance);

	public void Dispose()
	{
		if (_instance is IDisposable disposable)
		{
			disposable.Dispose();
		}
	}

	public InstanceFactory(Type registerType, Type registerImplementation, object instance)
	{
		if (!Container.IsValidAssignment(registerType, registerImplementation))
		{
			throw new RegistrationTypeException(registerImplementation, "InstanceFactory");
		}
		_registerType = registerType;
		_registerImplementation = registerImplementation;
		_instance = instance;
	}

	public override object GetObject(Container container, NamedParameterOverloads parameters, ResolveOptions options)
	{
		return _instance;
	}

	public override void SetConstructor(ConstructorInfo constructor)
	{
		throw new ConstructorResolutionException("Constructor selection is not possible for instance factory registrations");
	}
}
