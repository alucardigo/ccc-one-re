using System;

namespace CCC.Touch.Framework.Diagnostics;

public sealed class CameraExceptionRoutingStrategy : IExceptionRoutingStrategy
{
	public bool IsServerTraceRequired(Exception ex)
	{
		switch (ex.HResult)
		{
		case -1072873821:
			return false;
		case -2147024891:
			if (!ex.StackTrace.Contains("CameraUI"))
			{
				return !ex.StackTrace.Contains("CameraCaptureUI");
			}
			return false;
		default:
			return true;
		}
	}
}
