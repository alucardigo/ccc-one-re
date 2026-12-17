using System;
using System.Runtime.InteropServices;

namespace CCC.Touch.Framework.Diagnostics;

public class SystemInformation
{
	private struct SYSTEM_INFO
	{
		public ushort wProcessorArchitecture;

		public ushort wReserved;

		public uint dwPageSize;

		public IntPtr lpMinimumApplicationAddress;

		public IntPtr lpMaximumApplicationAddress;

		public UIntPtr dwActiveProcessorMask;

		public uint dwNumberOfProcessors;

		public uint dwProcessorType;

		public uint dwAllocationGranularity;

		public ushort wProcessorLevel;

		public ushort wProcessorRevision;
	}

	private static SystemInfo _sInfo;

	public static SystemInfo NativeInfo
	{
		get
		{
			if (_sInfo != null)
			{
				return _sInfo;
			}
			SYSTEM_INFO lpSystemInfo = default;
			GetNativeSystemInfo(ref lpSystemInfo);
			_sInfo = new SystemInfo
			{
				ProcessorTypeId = lpSystemInfo.dwProcessorType,
				ProcessorArchitectureId = lpSystemInfo.wProcessorArchitecture,
				ProcessorLevel = lpSystemInfo.wProcessorLevel,
				ProcessorRevision = lpSystemInfo.wProcessorRevision,
				NumberOfProcessors = lpSystemInfo.dwNumberOfProcessors,
				AllocationGranularity = lpSystemInfo.dwAllocationGranularity,
				ProcessorArchitecture = (ProcessorArchitecture)(Enum.IsDefined(typeof(ProcessorArchitecture), lpSystemInfo.wProcessorArchitecture) ? lpSystemInfo.wProcessorArchitecture : ushort.MaxValue),
				ProcessorType = (Enum.IsDefined(typeof(ProcessorType), lpSystemInfo.dwProcessorType) ? ((ProcessorType)lpSystemInfo.dwProcessorType) : ProcessorType.Unknown)
			};
			return _sInfo;
		}
	}

	public static bool IsProcessorFeaturePresent(ProcessorFeature feature)
	{
		return IsProcessorFeaturePresent((uint)feature);
	}

	[DllImport("kernel32.dll")]
	private static extern void GetNativeSystemInfo(ref SYSTEM_INFO lpSystemInfo);

	[DllImport("kernel32.dll")]
	private static extern bool IsProcessorFeaturePresent(uint ProcessorFeature);
}
