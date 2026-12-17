using System.Reflection;

namespace CCC.Touch.Framework.Extensions;

public static class EventInfoExtensions
{
	public static MethodInfo GetAddMethod(this EventInfo e, bool nonPublic = false)
	{
		if ((object)e.AddMethod != null && (e.AddMethod.IsPublic | nonPublic))
		{
			return e.AddMethod;
		}
		return null;
	}

	public static MethodInfo GetRemoveMethod(this EventInfo e, bool nonPublic = false)
	{
		if ((object)e.RemoveMethod != null && (e.RemoveMethod.IsPublic | nonPublic))
		{
			return e.RemoveMethod;
		}
		return null;
	}
}
