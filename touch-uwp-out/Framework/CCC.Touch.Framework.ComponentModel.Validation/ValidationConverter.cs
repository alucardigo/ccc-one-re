using System.Reflection;

namespace CCC.Touch.Framework.ComponentModel.Validation;

public sealed class ValidationConverter
{
	private readonly MethodInfo _methodInfo;

	public ValidationConverter(MethodInfo methodInfo)
	{
		_methodInfo = methodInfo;
	}

	public object Convert(object obj)
	{
		return _methodInfo.Invoke(null, new object[1] { obj });
	}
}
