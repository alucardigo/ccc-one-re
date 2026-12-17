using System;
using System.Threading.Tasks;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Framework.Serialization;

public abstract class SerializerBase<TInput, TOutput> : ISerializer<TInput, TOutput>
{
	protected readonly IContainer Container;

	protected SerializerBase(IContainer container)
	{
		Container = container;
	}

	public virtual async Task<TInput> DeserializeAsync(TOutput value)
	{
		try
		{
			return await DeserializeOverrideAsync(value).ConfigureAwait(continueOnCapturedContext: false);
		}
		catch (Exception innerException)
		{
			throw new CCCException($"Error deserializing [{typeof(TInput).FullName}]", innerException);
		}
	}

	public virtual async Task<TOutput> SerializeAsync(TInput value, TOutput parent)
	{
		try
		{
			TOutput result = CreateResultOverride();
			await SerializeOverrideAsync(value, parent, result).ConfigureAwait(continueOnCapturedContext: false);
			return result;
		}
		catch (Exception innerException)
		{
			throw new CCCException($"Error serializing [{typeof(TInput).FullName}]", innerException);
		}
	}

	protected abstract TOutput CreateResultOverride();

	protected abstract Task<TInput> DeserializeOverrideAsync(TOutput value);

	protected abstract Task SerializeOverrideAsync(TInput value, TOutput parent, TOutput element);

	protected virtual Task<TType> ConstructAsync<TType>(TOutput rootNode)
	{
		return Container.Resolve<ISerializer<TType, TOutput>>().DeserializeAsync(rootNode);
	}

	protected virtual Task<TOutput> DeconstructAsync<TType>(TType value, TOutput parent)
	{
		return Container.Resolve<ISerializer<TType, TOutput>>().SerializeAsync(value, parent);
	}
}
