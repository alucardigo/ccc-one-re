using System;
using System.Linq;
using System.Threading.Tasks;
using System.Xml.Linq;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Framework.Serialization;

public abstract class XmlSerializerBase<T> : SerializerBase<T, XElement>, IXmlSerializer<T>, ISerializer<T, XElement>
{
	public abstract string RootNode { get; }

	protected virtual Func<T, XElement, bool> ElementFilter => null;

	protected XmlSerializerBase(IContainer container)
		: base(container)
	{
	}

	public override async Task<XElement> SerializeAsync(T value, XElement parent)
	{
		XElement result = CreateResultOverride();
		if (parent != null)
		{
			XElement xElement = ((ElementFilter == null) ? parent.Element(parent.Name.Namespace.GetName(RootNode)) : parent.Elements(parent.Name.Namespace.GetName(RootNode)).SingleOrDefault((XElement x) => ElementFilter(value, x)));
			if (xElement != null)
			{
				result = xElement;
			}
			else
			{
				parent.Add(result);
			}
		}
		await SerializeOverrideAsync(value, parent, result).ConfigureAwait(continueOnCapturedContext: false);
		return result;
	}

	public override Task<T> DeserializeAsync(XElement rootNode)
	{
		Guard.AssertXElementName(RootNode, rootNode.Name.LocalName);
		return base.DeserializeAsync(rootNode);
	}

	protected override Task<TType> ConstructAsync<TType>(XElement rootNode)
	{
		return ConstructAsync<TType>(rootNode, null);
	}

	protected Task<TType> ConstructAsync<TType>(XElement rootNode, string name)
	{
		if (string.IsNullOrEmpty(name) || !Container.TryResolve<IXmlSerializer<TType>>(out var resolvedType, name))
		{
			resolvedType = Container.Resolve<IXmlSerializer<TType>>();
		}
		if (rootNode == null)
		{
			return Task.FromResult<TType>(default);
		}
		if (resolvedType == null)
		{
			Container.TryResolve<IXmlSerializer<TType>>(out resolvedType, rootNode.Name.LocalName);
		}
		return resolvedType.DeserializeAsync(rootNode);
	}

	protected Task<XElement> DeconstructOptionalAsync<TType>(TType value, XElement parent)
	{
		if (value == null)
		{
			XElement xElement = parent.Element(parent.Name.Namespace.GetName(RootNode));
			xElement?.Remove();
			return Task.FromResult(xElement);
		}
		return DeconstructAsync(value, parent);
	}

	protected override Task<XElement> DeconstructAsync<TType>(TType value, XElement parent)
	{
		Guard.Require<ArgumentNullException>(value != null, "value");
		return Container.Resolve<IXmlSerializer<TType>>().SerializeAsync(value, parent);
	}

	protected Task<XElement> DeconstructAsync<TType>(TType value, XElement parent, string name)
	{
		Guard.Require<ArgumentNullException>(value != null, "value");
		Guard.Require<ArgumentNullException>(!string.IsNullOrEmpty(name), "name");
		if (string.IsNullOrEmpty(name) || !Container.TryResolve<IXmlSerializer<TType>>(out var resolvedType, name))
		{
			resolvedType = Container.Resolve<IXmlSerializer<TType>>();
		}
		return resolvedType.SerializeAsync(value, parent);
	}
}
