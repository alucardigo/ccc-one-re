using CCC.Touch.Estimating.Serialization.PathwaysXml;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.IoC;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Views.Workfile.Services;

public abstract class WorkfileServiceBase : CompositeObject
{
	protected readonly IContainer Container;

	protected readonly IPathwaysXmlManager PathwaysXmlManager;

	protected readonly IMessengerHub Messenger;

	protected WorkfileServiceBase(IContainer container)
	{
		Guard.RequireIsNotNull(container, "container");
		Container = container;
		PathwaysXmlManager = container.Resolve<IPathwaysXmlManager>();
		Messenger = container.Resolve<IMessengerHub>();
	}
}
