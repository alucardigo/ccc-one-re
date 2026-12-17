namespace CCC.Touch.Framework.Diagnostics;

public class ErrorCodes
{
	public class DirectX
	{
		public const int DXGI_ERROR_DEVICE_REMOVED = -2005270523;
	}

	public class MediaFoundation
	{
		public const int MF_E_NOT_INITIALIZED = -1072875850;

		public const int MF_E_VIDEO_RECORDING_DEVICE_PREEMPTED = -1072873821;

		public const int MF_E_INVALIDREQUEST = -1072875854;

		public const int MF_E_INVALIDOP = -1072845852;

		public const int MF_E_HW_MFT_FAILED_START_STREAMING = -1072875772;

		public const int MF_E_INVALID_STATE_TRANSITION = -1072873854;
	}

	public class Win32
	{
		public const int ERROR_FILE_HANDLE_REVOKED = -2147024090;
	}

	public class Common
	{
		public const int E_ACCESSDENIED = -2147024891;
	}
}
