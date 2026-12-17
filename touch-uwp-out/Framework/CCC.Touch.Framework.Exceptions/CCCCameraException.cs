namespace CCC.Touch.Framework.Exceptions;

public class CCCCameraException : CCCException
{
	public CCCCameraException(uint code, string message)
		: base(message + " code (" + code + ")")
	{
	}
}
