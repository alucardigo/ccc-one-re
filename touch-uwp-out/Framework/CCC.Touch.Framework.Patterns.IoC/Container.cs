using System;
using System.Collections.Generic;
using System.Linq;
using System.Reflection;
using CCC.Touch.Framework.Collections;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Diagnostics.Tracing;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.Patterns.IoC;

public class Container : IDisposable, IContainer
{
	private readonly Dictionary<Type, IModule> _modules = new Dictionary<Type, IModule>();

	private readonly object _autoRegisterLock = new object();

	private readonly Container _parent;

	private readonly SafeDictionary<TypeRegistration, ObjectFactoryBase> _registeredTypes;

	private bool _disposed;

	private readonly Guid _containerId = Guid.NewGuid();

	public bool IsDisposed => _disposed;

	internal static bool IsValidAssignment(Type registerType, Type registerImplementation)
	{
		if (!TypeExtensions.IsGenericTypeDefinition(registerType))
		{
			if (!TypeExtensions.IsAssignableFrom(registerType, registerImplementation))
			{
				return false;
			}
		}
		else if (TypeExtensions.IsInterface(registerType))
		{
			if (!TypeExtensions.FindInterfaces(registerImplementation, (Type t, object o) => t.Name == registerType.Name, null).Any())
			{
				return false;
			}
		}
		else if (TypeExtensions.IsAbstract(registerType) && (object)TypeExtensions.BaseType(registerImplementation) != registerType)
		{
			return false;
		}
		return true;
	}

	public Container()
	{
		_registeredTypes = new SafeDictionary<TypeRegistration, ObjectFactoryBase>();
		registerDefaultTypes();
	}

	private Container(Container parent)
	{
		_parent = parent;
		_registeredTypes = new SafeDictionary<TypeRegistration, ObjectFactoryBase>();
		registerDefaultTypes();
	}

	public void RegisterModule<TModule>() where TModule : class, IModule
	{
		if (_modules.ContainsKey(typeof(TModule)))
		{
			throw new Exception("Unable to load module " + typeof(TModule).Name + " because it is already registered.");
		}
		Register<TModule>();
		TModule val = Resolve<TModule>();
		val.Load(this);
		_modules.Add(typeof(TModule), val);
	}

	public void AutoRegister(IEnumerable<Assembly> assemblies = null, bool ignoreDuplicateImplementations = true, Func<Type, bool> registrationPredicate = null)
	{
		if (assemblies == null)
		{
			assemblies = new Assembly[1] { TypeExtensions.Assembly(GetType()) };
		}
		autoRegisterInternal(assemblies, ignoreDuplicateImplementations, registrationPredicate);
	}

	public void BuildUp(object input, ResolveOptions resolveOptions = null)
	{
		if (resolveOptions == null)
		{
			resolveOptions = ResolveOptions.Default;
		}
		buildUpInternal(input, resolveOptions);
	}

	public bool CanResolve(Type resolveType, string name = null, NamedParameterOverloads parameters = null, ResolveOptions options = null)
	{
		Guard.Require<ArgumentNullException>((object)resolveType != null, "resolveType");
		if (parameters == null)
		{
			parameters = NamedParameterOverloads.Default;
		}
		if (options == null)
		{
			options = ResolveOptions.Default;
		}
		TypeRegistration registration = (string.IsNullOrEmpty(name) ? new TypeRegistration(resolveType) : new TypeRegistration(resolveType, name));
		return canResolveInternal(registration, parameters, options);
	}

	public bool CanResolve<TResolveType>(string name = null, NamedParameterOverloads parameters = null, ResolveOptions options = null) where TResolveType : class
	{
		if (parameters == null)
		{
			parameters = NamedParameterOverloads.Default;
		}
		if (options == null)
		{
			options = ResolveOptions.Default;
		}
		return CanResolve(typeof(TResolveType), name, parameters, options);
	}

	public Container CreateChildContainer()
	{
		return new Container(this);
	}

	public Container CreateSiblingContainer()
	{
		return new Container(_parent);
	}

	public RegisterOptions Register(Type registerType)
	{
		return registerInternal(registerType, string.Empty, getDefaultObjectFactory(registerType, registerType));
	}

	public RegisterOptions Register(Type registerType, string name)
	{
		return registerInternal(registerType, name, getDefaultObjectFactory(registerType, registerType));
	}

	public RegisterOptions Register(Type registerType, Type registerImplementation)
	{
		return registerInternal(registerType, string.Empty, getDefaultObjectFactory(registerType, registerImplementation));
	}

	public RegisterOptions Register(Type registerType, Type registerImplementation, string name)
	{
		return registerInternal(registerType, name, getDefaultObjectFactory(registerType, registerImplementation));
	}

	public RegisterOptions Register(Type registerType, object instance)
	{
		return registerInternal(registerType, string.Empty, new InstanceFactory(registerType, registerType, instance));
	}

	public RegisterOptions Register(Type registerType, object instance, string name)
	{
		return registerInternal(registerType, name, new InstanceFactory(registerType, registerType, instance));
	}

	public RegisterOptions Register(Type registerType, Type registerImplementation, object instance)
	{
		return registerInternal(registerType, string.Empty, new InstanceFactory(registerType, registerImplementation, instance));
	}

	public RegisterOptions Register(Type registerType, Type registerImplementation, object instance, string name)
	{
		return registerInternal(registerType, name, new InstanceFactory(registerType, registerImplementation, instance));
	}

	public RegisterOptions Register(Type registerType, Func<Container, NamedParameterOverloads, object> factory)
	{
		return registerInternal(registerType, string.Empty, new DelegateFactory(registerType, factory));
	}

	public RegisterOptions Register(Type registerType, Func<Container, NamedParameterOverloads, object> factory, string name)
	{
		return registerInternal(registerType, name, new DelegateFactory(registerType, factory));
	}

	public RegisterOptions Register<TRegisterType>() where TRegisterType : class
	{
		return Register(typeof(TRegisterType));
	}

	public RegisterOptions Register<TRegisterType>(string name) where TRegisterType : class
	{
		return Register(typeof(TRegisterType), name);
	}

	public RegisterOptions Register<TRegisterType, TRegisterImplementation>() where TRegisterType : class where TRegisterImplementation : class, TRegisterType
	{
		return Register(typeof(TRegisterType), typeof(TRegisterImplementation));
	}

	public RegisterOptions Register<TRegisterType, TRegisterImplementation>(string name) where TRegisterType : class where TRegisterImplementation : class, TRegisterType
	{
		return Register(typeof(TRegisterType), typeof(TRegisterImplementation), name);
	}

	public RegisterOptions Register<TRegisterType>(TRegisterType instance) where TRegisterType : class
	{
		return Register(typeof(TRegisterType), instance);
	}

	public void Register<TRegisterType, TRegisterType2>(TRegisterType instance) where TRegisterType2 : class, TRegisterType
	{
		Register(typeof(TRegisterType), instance);
		Register(typeof(TRegisterType2), instance);
	}

	public RegisterOptions Register<TRegisterType>(TRegisterType instance, string name) where TRegisterType : class
	{
		return Register(typeof(TRegisterType), instance, name);
	}

	public RegisterOptions Register<TRegisterType, TRegisterImplementation>(TRegisterImplementation instance) where TRegisterType : class where TRegisterImplementation : class, TRegisterType
	{
		return Register(typeof(TRegisterType), typeof(TRegisterImplementation), instance);
	}

	public RegisterOptions Register<TRegisterType, TRegisterImplementation>(TRegisterImplementation instance, string name) where TRegisterType : class where TRegisterImplementation : class, TRegisterType
	{
		return Register(typeof(TRegisterType), typeof(TRegisterImplementation), instance, name);
	}

	public RegisterOptions Register<TRegisterType>(Func<Container, NamedParameterOverloads, TRegisterType> factory) where TRegisterType : class
	{
		if (factory == null)
		{
			throw new ArgumentNullException("factory");
		}
		return Register(typeof(TRegisterType), factory);
	}

	public RegisterOptions Register<TRegisterType>(Func<Container, NamedParameterOverloads, TRegisterType> factory, string name) where TRegisterType : class
	{
		if (factory == null)
		{
			throw new ArgumentNullException("factory");
		}
		return Register(typeof(TRegisterType), factory, name);
	}

	public MultiRegisterOptions RegisterMultiple<TRegisterType>(IEnumerable<Type> implementationTypes)
	{
		return RegisterMultiple(typeof(TRegisterType), implementationTypes);
	}

	public MultiRegisterOptions RegisterMultiple(Type registrationType, IEnumerable<Type> implementationTypes)
	{
		if (implementationTypes == null)
		{
			throw new ArgumentNullException("implementationTypes", "types is null.");
		}
		Type[] array = (implementationTypes as Type[]) ?? implementationTypes.ToArray();
		Type[] array2 = array;
		foreach (Type type in array2)
		{
			if (!TypeExtensions.IsAssignableFrom(registrationType, type))
			{
				throw new ArgumentException(string.Format("types: The type {0} is not assignable from {1}", new object[2] { registrationType.FullName, type.FullName }));
			}
		}
		if (array.Count() != array.Distinct().Count())
		{
			throw new ArgumentException("types: The same implementation type cannot be specificed multiple times");
		}
		return new MultiRegisterOptions(array.Select((Type type2) => Register(registrationType, type2, type2.FullName)).ToList());
	}

	public object Resolve(Type resolveType, string name, NamedParameterOverloads parameters, ResolveOptions options)
	{
		Guard.Require<ArgumentNullException>((object)resolveType != null, "resolveType");
		if (parameters == null)
		{
			parameters = NamedParameterOverloads.Default;
		}
		if (options == null)
		{
			options = ResolveOptions.Default;
		}
		TypeRegistration registration = (string.IsNullOrEmpty(name) ? new TypeRegistration(resolveType) : new TypeRegistration(resolveType, name));
		return resolveInternal(registration, parameters, options);
	}

	public TResolveType Resolve<TResolveType>(string name = null, NamedParameterOverloads parameters = null, ResolveOptions options = null) where TResolveType : class
	{
		if (parameters == null)
		{
			parameters = NamedParameterOverloads.Default;
		}
		if (options == null)
		{
			options = ResolveOptions.Default;
		}
		TypeRegistration registration = (string.IsNullOrEmpty(name) ? new TypeRegistration(typeof(TResolveType)) : new TypeRegistration(typeof(TResolveType), name));
		return (TResolveType)resolveInternal(registration, parameters, options);
	}

	public IEnumerable<object> ResolveAll(Type resolveType, NamedParameterOverloads parameters, bool includeUnnamed)
	{
		return resolveAllInternal(resolveType, parameters, includeUnnamed);
	}

	public IEnumerable<object> ResolveAll(Type resolveType, bool includeUnnamed)
	{
		return resolveAllInternal(resolveType, NamedParameterOverloads.Default, includeUnnamed);
	}

	public IEnumerable<object> ResolveAll(Type resolveType)
	{
		return ResolveAll(resolveType, includeUnnamed: false);
	}

	public IEnumerable<TResolveType> ResolveAll<TResolveType>(NamedParameterOverloads parameters) where TResolveType : class
	{
		return ResolveAll(typeof(TResolveType), parameters, includeUnnamed: true).Cast<TResolveType>();
	}

	public IEnumerable<TResolveType> ResolveAll<TResolveType>(bool includeUnnamed) where TResolveType : class
	{
		return ResolveAll(typeof(TResolveType), includeUnnamed).Cast<TResolveType>();
	}

	public IEnumerable<TResolveType> ResolveAll<TResolveType>() where TResolveType : class
	{
		return ResolveAll<TResolveType>(includeUnnamed: true);
	}

	public bool TryResolve(Type resolveType, out object resolvedType, string name = null, NamedParameterOverloads parameters = null, ResolveOptions options = null)
	{
		Guard.Require<ArgumentNullException>((object)resolveType != null, "resolveType");
		if (parameters == null)
		{
			parameters = NamedParameterOverloads.Default;
		}
		if (options == null)
		{
			options = ResolveOptions.Default;
		}
		TypeRegistration registration = (string.IsNullOrEmpty(name) ? new TypeRegistration(resolveType) : new TypeRegistration(resolveType, name));
		return tryResolveInternal(registration, parameters, options, out resolvedType);
	}

	public bool TryResolve<TResolveType>(out TResolveType resolvedType, string name = null, NamedParameterOverloads parameters = null, ResolveOptions options = null) where TResolveType : class
	{
		if (parameters == null)
		{
			parameters = NamedParameterOverloads.Default;
		}
		if (options == null)
		{
			options = ResolveOptions.Default;
		}
		bool result = TryResolve(typeof(TResolveType), out var resolvedType2, name, parameters, options);
		resolvedType = (TResolveType)resolvedType2;
		return result;
	}

	public void Dispose()
	{
		if (!_disposed)
		{
			_disposed = true;
			_registeredTypes.Dispose();
			GC.SuppressFinalize(this);
		}
	}

	internal RegisterOptions AddUpdateRegistration(TypeRegistration typeRegistration, ObjectFactoryBase factory)
	{
		_registeredTypes[typeRegistration] = factory;
		return new RegisterOptions(this, typeRegistration);
	}

	internal object ConstructType(Type implementationType, ConstructorInfo constructor, ResolveOptions options)
	{
		return ConstructType(implementationType, constructor, NamedParameterOverloads.Default, options);
	}

	internal object ConstructType(Type implementationType, NamedParameterOverloads parameters, ResolveOptions options)
	{
		return ConstructType(implementationType, null, parameters, options);
	}

	internal object ConstructType(Type implementationType, ConstructorInfo constructor, NamedParameterOverloads parameters, ResolveOptions options)
	{
		Guard.Require<InvalidOperationException>(!_disposed, "Container is disposed.");
		if ((object)constructor == null)
		{
			constructor = getBestConstructor(implementationType, parameters, options) ?? getTypeConstructors(implementationType).LastOrDefault();
		}
		if ((object)constructor == null)
		{
			throw new ResolutionException(implementationType);
		}
		ParameterInfo[] parameters2 = constructor.GetParameters();
		object[] array = new object[parameters2.Count()];
		for (int i = 0; i < parameters2.Count(); i++)
		{
			ParameterInfo parameterInfo = parameters2[i];
			try
			{
				array[i] = (parameters.ContainsKey(parameterInfo.Name) ? parameters[parameterInfo.Name] : resolveInternal(new TypeRegistration(parameterInfo.ParameterType), NamedParameterOverloads.Default, options));
			}
			catch (ResolutionException innerException)
			{
				throw new ResolutionException(implementationType, innerException);
			}
			catch (Exception innerException2)
			{
				throw new ResolutionException(implementationType, innerException2);
			}
		}
		try
		{
			return constructor.Invoke(array);
		}
		catch (Exception innerException3)
		{
			throw new ResolutionException(implementationType, innerException3);
		}
	}

	internal ObjectFactoryBase GetCurrentFactory(TypeRegistration registration)
	{
		Guard.Require<InvalidOperationException>(!_disposed, "Container is disposed.");
		_registeredTypes.TryGetValue(registration, out var value);
		return value;
	}

	internal RegisterOptions RegisterInternal(Type registerType, string name, ObjectFactoryBase factory)
	{
		Guard.Require<InvalidOperationException>(!_disposed, "Container is disposed.");
		TypeRegistration typeRegistration = new TypeRegistration(registerType, name);
		return AddUpdateRegistration(typeRegistration, factory);
	}

	internal void RemoveRegistration(TypeRegistration typeRegistration)
	{
		Guard.Require<InvalidOperationException>(!_disposed, "Container is disposed.");
		_registeredTypes.Remove(typeRegistration);
	}

	private static ObjectFactoryBase getDefaultObjectFactory(Type registerType, Type registerImplementation)
	{
		if (TypeExtensions.IsInterface(registerType) || TypeExtensions.IsAbstract(registerType))
		{
			return new SingletonFactory(registerType, registerImplementation);
		}
		return new MultiInstanceFactory(registerType, registerImplementation);
	}

	private static IEnumerable<ConstructorInfo> getTypeConstructors(Type type)
	{
		return from ctor in TypeExtensions.GetConstructors(type)
			orderby ctor.GetParameters().Count() descending
			select ctor;
	}

	private static bool isAutomaticLazyFactoryRequest(Type type)
	{
		if (!TypeExtensions.IsGenericType(type))
		{
			return false;
		}
		Type genericTypeDefinition = type.GetGenericTypeDefinition();
		if ((object)genericTypeDefinition == typeof(Func<>))
		{
			return true;
		}
		if ((object)genericTypeDefinition == typeof(Func<, >) && (object)TypeExtensions.GetGenericArguments(type)[0] == typeof(string))
		{
			return true;
		}
		if ((object)genericTypeDefinition == typeof(Func<, , >) && (object)TypeExtensions.GetGenericArguments(type)[0] == typeof(string) && (object)TypeExtensions.GetGenericArguments(type)[1] == typeof(IDictionary<string, object>))
		{
			return true;
		}
		return false;
	}

	private static bool isIEnumerableRequest(Type type)
	{
		if (!TypeExtensions.IsGenericType(type))
		{
			return false;
		}
		if ((object)type.GetGenericTypeDefinition() == typeof(IEnumerable<>))
		{
			return true;
		}
		return false;
	}

	private static bool isIgnoredType(Type type, Func<Type, bool> registrationPredicate)
	{
		List<Func<Type, bool>> list = new List<Func<Type, bool>>
		{
			(Type t) => t.FullName.StartsWith("System.", StringComparison.Ordinal),
			(Type t) => t.FullName.StartsWith("Microsoft.", StringComparison.Ordinal),
			(Type t) => TypeExtensions.IsPrimitive(t),
			(Type t) => TypeExtensions.GetConstructors(t).Length == 0 && !TypeExtensions.IsInterface(t) && !TypeExtensions.IsAbstract(t)
		};
		if (registrationPredicate != null)
		{
			list.Add((Type t) => !registrationPredicate(t));
		}
		return list.Any((Func<Type, bool> check) => check(type));
	}

	private RegisterOptions addUpdateRegistration(TypeRegistration typeRegistration, ObjectFactoryBase factory)
	{
		_registeredTypes[typeRegistration] = factory;
		return new RegisterOptions(this, typeRegistration);
	}

	private void autoRegisterInternal(IEnumerable<Assembly> assemblies, bool ignoreDuplicateImplementations, Func<Type, bool> registrationPredicate)
	{
		lock (_autoRegisterLock)
		{
			List<Type> source = (from t in assemblies.SelectMany((Assembly a) => a.SafeGetTypes())
				where !isIgnoredType(t, registrationPredicate)
				select t).ToList();
			IEnumerable<Type> enumerable = source.Where((Type type3) => TypeExtensions.IsClass(type3) && !TypeExtensions.IsAbstract(type3) && (object)type3 != GetType() && (object)type3.DeclaringType != GetType() && !TypeExtensions.IsGenericTypeDefinition(type3));
			Type[] array = (enumerable as Type[]) ?? enumerable.ToArray();
			Type[] array2 = array;
			foreach (Type type in array2)
			{
				registerInternal(type, string.Empty, getDefaultObjectFactory(type, type));
			}
			foreach (Type item in source.Where((Type type3) => (TypeExtensions.IsInterface(type3) || TypeExtensions.IsAbstract(type3)) && (object)type3.DeclaringType != GetType() && !TypeExtensions.IsGenericTypeDefinition(type3)))
			{
				Type check = item;
				IEnumerable<Type> enumerable2 = array.Where((Type implementationType) => TypeExtensions.GetInterfaces(implementationType).Contains(check) || (object)TypeExtensions.BaseType(implementationType) == check).ToArray();
				if (!ignoreDuplicateImplementations && enumerable2.Count() > 1)
				{
					throw new AutoRegistrationException(item, enumerable2);
				}
				Type type2 = enumerable2.FirstOrDefault();
				if ((object)type2 != null)
				{
					registerInternal(item, string.Empty, getDefaultObjectFactory(item, type2));
				}
			}
		}
	}

	private void buildUpInternal(object input, ResolveOptions resolveOptions)
	{
		foreach (PropertyInfo item in from property in TypeExtensions.GetProperties(input.GetType())
			where (object)PropertyInfoExtensions.GetGetMethod(property) != null && (object)PropertyInfoExtensions.GetSetMethod(property) != null && !TypeExtensions.IsValueType(property.PropertyType)
			select property)
		{
			if (item.GetValue(input, null) == null)
			{
				try
				{
					item.SetValue(input, resolveInternal(new TypeRegistration(item.PropertyType), NamedParameterOverloads.Default, resolveOptions), null);
				}
				catch (ResolutionException)
				{
				}
			}
		}
	}

	private bool canConstruct(ConstructorInfo ctor, NamedParameterOverloads parameters, ResolveOptions options)
	{
		Guard.Require<InvalidOperationException>(!_disposed, "Container is disposed.");
		if (parameters == null)
		{
			throw new ArgumentNullException("parameters");
		}
		ParameterInfo[] parameters2 = ctor.GetParameters();
		foreach (ParameterInfo parameterInfo in parameters2)
		{
			if (string.IsNullOrEmpty(parameterInfo.Name))
			{
				return false;
			}
			bool flag = parameters.ContainsKey(parameterInfo.Name);
			if (TypeExtensions.IsPrimitive(parameterInfo.ParameterType) && !flag)
			{
				return false;
			}
			if (!flag && !canResolveInternal(new TypeRegistration(parameterInfo.ParameterType), NamedParameterOverloads.Default, options))
			{
				return false;
			}
		}
		return true;
	}

	private bool canResolveInternal(TypeRegistration registration, NamedParameterOverloads parameters, ResolveOptions options)
	{
		Guard.Require<InvalidOperationException>(!_disposed, "Container is disposed.");
		if (parameters == null)
		{
			throw new ArgumentNullException("parameters");
		}
		Type type = registration.Type;
		string name = registration.Name;
		if (_registeredTypes.TryGetValue(new TypeRegistration(type, name), out var value))
		{
			if (value.AssumeConstruction)
			{
				return true;
			}
			if ((object)value.Constructor == null)
			{
				return (object)getBestConstructor(value.CreatesType, parameters, options) != null;
			}
			return canConstruct(value.Constructor, parameters, options);
		}
		if (!string.IsNullOrEmpty(name) && options.NamedResolutionFailureAction == NamedResolutionFailureActions.Fail)
		{
			if (_parent != null)
			{
				return _parent.canResolveInternal(registration, parameters, options);
			}
			return false;
		}
		if (!string.IsNullOrEmpty(name) && options.NamedResolutionFailureAction == NamedResolutionFailureActions.AttemptUnnamedResolution && _registeredTypes.TryGetValue(new TypeRegistration(type), out value))
		{
			if (value.AssumeConstruction)
			{
				return true;
			}
			return (object)getBestConstructor(value.CreatesType, parameters, options) != null;
		}
		if (isAutomaticLazyFactoryRequest(type))
		{
			return true;
		}
		if (isIEnumerableRequest(registration.Type))
		{
			return true;
		}
		if (options.UnregisteredResolutionAction == UnregisteredResolutionActions.AttemptResolve || (TypeExtensions.IsGenericType(type) && options.UnregisteredResolutionAction == UnregisteredResolutionActions.GenericsOnly))
		{
			if ((object)getBestConstructor(type, parameters, options) == null)
			{
				if (_parent != null)
				{
					return _parent.canResolveInternal(registration, parameters, options);
				}
				return false;
			}
			return true;
		}
		if (_parent != null)
		{
			return _parent.canResolveInternal(registration, parameters, options);
		}
		return false;
	}

	private ConstructorInfo getBestConstructor(Type type, NamedParameterOverloads parameters, ResolveOptions options)
	{
		if (parameters == null)
		{
			throw new ArgumentNullException("parameters");
		}
		if (TypeExtensions.IsValueType(type))
		{
			return null;
		}
		return getTypeConstructors(type).FirstOrDefault((ConstructorInfo ctor) => canConstruct(ctor, parameters, options));
	}

	private object getIEnumerableRequest(Type type)
	{
		return GetType().GetGenericMethod(CCC.Touch.Framework.Extensions.BindingFlags.Instance | CCC.Touch.Framework.Extensions.BindingFlags.Public, "ResolveAll", TypeExtensions.GetGenericArguments(type), new Type[1] { typeof(bool) }).Invoke(this, new object[1] { false });
	}

	private ObjectFactoryBase getParentObjectFactory(TypeRegistration registration)
	{
		if (_parent == null)
		{
			return null;
		}
		if (_parent._registeredTypes.TryGetValue(registration, out var value))
		{
			return value.GetFactoryForChildContainer(_parent);
		}
		return _parent.getParentObjectFactory(registration);
	}

	private IEnumerable<TypeRegistration> getParentRegistrationsForType(Type resolveType)
	{
		if (_parent == null)
		{
			return new TypeRegistration[0];
		}
		return _parent._registeredTypes.Keys.Where((TypeRegistration tr) => (object)tr.Type == resolveType).Concat(_parent.getParentRegistrationsForType(resolveType));
	}

	private void registerDefaultTypes()
	{
		Guard.Require<InvalidOperationException>(!_disposed, "Container is disposed.");
		Register((IContainer)this);
	}

	private RegisterOptions registerInternal(Type registerType, string name, ObjectFactoryBase factory)
	{
		Guard.Require<InvalidOperationException>(!_disposed, "Container is disposed.");
		TypeRegistration typeRegistration = new TypeRegistration(registerType, name);
		return addUpdateRegistration(typeRegistration, factory);
	}

	private IEnumerable<object> resolveAllInternal(Type resolveType, NamedParameterOverloads parameters, bool includeUnnamed)
	{
		Guard.Require<InvalidOperationException>(!_disposed, "Container is disposed.");
		IEnumerable<TypeRegistration> source = _registeredTypes.Keys.Where((TypeRegistration tr) => (object)tr.Type == resolveType).Concat(getParentRegistrationsForType(resolveType));
		if (!includeUnnamed)
		{
			source = source.Where((TypeRegistration tr) => tr.Name != string.Empty);
		}
		return source.Select((TypeRegistration registration) => resolveInternal(registration, parameters, ResolveOptions.Default));
	}

	private object resolveInternal(TypeRegistration registration, NamedParameterOverloads parameters, ResolveOptions options)
	{
		Guard.Require<InvalidOperationException>(!_disposed, "Container is disposed.");
		if (_registeredTypes.TryGetValue(registration, out var value))
		{
			try
			{
				return value.GetObject(this, parameters, options);
			}
			catch (ResolutionException ex)
			{
				Tracer.Error(ex);
				throw;
			}
			catch (Exception ex2)
			{
				Tracer.Error(ex2);
				throw new ResolutionException(registration.Type, ex2);
			}
		}
		ObjectFactoryBase parentObjectFactory = getParentObjectFactory(registration);
		if (parentObjectFactory != null)
		{
			try
			{
				return parentObjectFactory.GetObject(this, parameters, options);
			}
			catch (ResolutionException ex3)
			{
				Tracer.Error(ex3);
				throw;
			}
			catch (Exception ex4)
			{
				Tracer.Error(ex4);
				throw new ResolutionException(registration.Type, ex4);
			}
		}
		if (!string.IsNullOrEmpty(registration.Name) && options.NamedResolutionFailureAction == NamedResolutionFailureActions.Fail)
		{
			throw new ResolutionException(registration.Type);
		}
		if (!string.IsNullOrEmpty(registration.Name) && options.NamedResolutionFailureAction == NamedResolutionFailureActions.AttemptUnnamedResolution && _registeredTypes.TryGetValue(new TypeRegistration(registration.Type, string.Empty), out value))
		{
			try
			{
				return value.GetObject(this, parameters, options);
			}
			catch (ResolutionException)
			{
				throw;
			}
			catch (Exception innerException)
			{
				throw new ResolutionException(registration.Type, innerException);
			}
		}
		if (isIEnumerableRequest(registration.Type))
		{
			return getIEnumerableRequest(registration.Type);
		}
		if ((options.UnregisteredResolutionAction == UnregisteredResolutionActions.AttemptResolve || (TypeExtensions.IsGenericType(registration.Type) && options.UnregisteredResolutionAction == UnregisteredResolutionActions.GenericsOnly)) && !TypeExtensions.IsAbstract(registration.Type) && !TypeExtensions.IsInterface(registration.Type))
		{
			return ConstructType(registration.Type, parameters, options);
		}
		throw new ResolutionException(registration.Type);
	}

	private bool tryResolveInternal(TypeRegistration registration, NamedParameterOverloads parameters, ResolveOptions options, out object result)
	{
		Guard.Require<InvalidOperationException>(!_disposed, "Container is disposed.");
		result = null;
		if (_registeredTypes.TryGetValue(registration, out var value))
		{
			result = value.GetObject(this, parameters, options);
			return true;
		}
		ObjectFactoryBase parentObjectFactory = getParentObjectFactory(registration);
		if (parentObjectFactory != null)
		{
			result = parentObjectFactory.GetObject(this, parameters, options);
			return true;
		}
		if (!string.IsNullOrEmpty(registration.Name) && options.NamedResolutionFailureAction == NamedResolutionFailureActions.Fail)
		{
			return false;
		}
		if (!string.IsNullOrEmpty(registration.Name) && options.NamedResolutionFailureAction == NamedResolutionFailureActions.AttemptUnnamedResolution && _registeredTypes.TryGetValue(new TypeRegistration(registration.Type, string.Empty), out value))
		{
			result = value.GetObject(this, parameters, options);
			return true;
		}
		if (isIEnumerableRequest(registration.Type))
		{
			result = getIEnumerableRequest(registration.Type);
			return true;
		}
		if ((options.UnregisteredResolutionAction == UnregisteredResolutionActions.AttemptResolve || (TypeExtensions.IsGenericType(registration.Type) && options.UnregisteredResolutionAction == UnregisteredResolutionActions.GenericsOnly)) && !TypeExtensions.IsAbstract(registration.Type) && !TypeExtensions.IsInterface(registration.Type))
		{
			result = ConstructType(registration.Type, parameters, options);
			return true;
		}
		return false;
	}
}
