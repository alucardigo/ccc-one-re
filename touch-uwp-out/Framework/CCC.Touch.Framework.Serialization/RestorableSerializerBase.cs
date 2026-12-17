using System;
using System.Threading.Tasks;
using System.Xml.Linq;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Diagnostics.Tracing;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Framework.Serialization;

public abstract class RestorableSerializerBase<T> : XmlSerializerBase<T> where T : class, ITrackable
{
	private readonly ITrackableManager<XElement> _trackableManager;

	protected RestorableSerializerBase(IContainer container)
		: base(container)
	{
		_trackableManager = container.Resolve<ITrackableManager<XElement>>();
	}

	public override async Task<T> DeserializeAsync(XElement rootNode)
	{
		ITrackable trackable;
		ITrackable result = (trackable = await base.DeserializeAsync(rootNode).ConfigureAwait(continueOnCapturedContext: false));
		if (trackable != null)
		{
			_trackableManager.TrackItem(trackable.ClientID, rootNode);
		}
		return (T)result;
	}

	public sealed override async Task<XElement> SerializeAsync(T value, XElement parent)
	{
		Guard.Require<ArgumentNullException>(value != null, "value");
		try
		{
			XElement element = _trackableManager.GetItem(value.ClientID);
			switch (value.TrackingFlag)
			{
			case TrackableFlag.New:
				Guard.Require<ArgumentNullException>(parent != null, "Cannot create a new xml element for type " + value.GetType());
				element = CreateResultOverride();
				parent.Add(element);
				_trackableManager.TrackItem(value.ClientID, element);
				break;
			case TrackableFlag.Deleted:
				_trackableManager.ReleaseItem(value.ClientID);
				return null;
			case TrackableFlag.None:
				Guard.Require<ArgumentNullException>(parent != null, "Parent missing for type " + value.GetType());
				Guard.Require<ArgumentNullException>(element != null, "Element missing for type " + value.GetType());
				parent.Add(element);
				return element;
			case TrackableFlag.Updated:
				Guard.Require<ArgumentNullException>(parent != null, "Parent missing for type " + value.GetType());
				Guard.Require<ArgumentNullException>(element != null, "Element missing for type " + value.GetType());
				parent.Add(element);
				break;
			}
			await SerializeOverrideAsync(value, parent, element).ConfigureAwait(continueOnCapturedContext: false);
			return element;
		}
		catch (Exception ex)
		{
			Tracer.Error(ex);
			throw;
		}
	}
}
