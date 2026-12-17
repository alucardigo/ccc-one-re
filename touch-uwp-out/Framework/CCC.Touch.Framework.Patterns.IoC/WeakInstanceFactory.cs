using System;
using System.Reflection;

namespace CCC.Touch.Framework.Patterns.IoC;

internal class WeakInstanceFactory : ObjectFactoryBase, IDisposable
{
	private readonly WeakReference _instance;

	private readonly Type _registerImplementation;

	private readonly Type _registerType;

	public override Type CreatesType => _registerImplementation;

	public override ObjectFactoryBase MultiInstanceVariant => new MultiInstanceFactory(_registerType, _registerImplementation);

	public override ObjectFactoryBase StrongReferenceVariant
	{
		get
		{
			object target = _instance.Target;
			if (target == null)
			{
				throw new WeakReferenceException(_registerType);
			}
			return new InstanceFactory(_registerType, _registerImplementation, target);
		}
	}

	public override ObjectFactoryBase WeakReferenceVariant => this;

	public void Dispose()
	{
		if (_instance.Target is IDisposable disposable)
		{
			disposable.Dispose();
		}
	}

	public WeakInstanceFactory(Type registerType, Type registerImplementation, object instance)
	{
		if (!Container.IsValidAssignment(registerType, registerImplementation))
		{
			throw new RegistrationTypeException(registerImplementation, "WeakInstanceFactory");
		}
		_registerType = registerType;
		_registerImplementation = registerImplementation;
		_instance = new WeakReference(instance);
	}

	public override object GetObject(Container container, NamedParameterOverloads parameters, ResolveOptions options)
	{
		return _instance.Target ?? throw new WeakReferenceException(_registerType);
	}

	public override void SetConstructor(ConstructorInfo constructor)
	{
		throw new ConstructorResolutionException("Constructor selection is not possible for instance factory registrations");
	}
}
