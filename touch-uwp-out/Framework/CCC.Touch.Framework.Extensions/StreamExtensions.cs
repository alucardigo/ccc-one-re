using System;
using System.IO;
using CCC.Touch.Framework.IO;

namespace CCC.Touch.Framework.Extensions;

public static class StreamExtensions
{
	private static readonly BufferPool _bufferPool = new BufferPool("StreamExtensions", 16, 8);

	public static void Write(this Stream stream, DateTime value)
	{
		stream.Write(value.Ticks);
	}

	public static void Write(this Stream stream, TimeSpan value)
	{
		stream.Write(value.Ticks);
	}

	public static void Write(this Stream stream, decimal value)
	{
		int[] bits = decimal.GetBits(value);
		for (int i = 0; i < bits.Length; i++)
		{
			stream.Write(bits[i]);
		}
	}

	public unsafe static void Write(this Stream stream, long value)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			fixed (byte* buffer = bufferLock.Buffer)
			{
				*(long*)buffer = value;
			}
			stream.Write(bufferLock.Buffer, 0, 8);
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public unsafe static void Write(this Stream stream, ulong value)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			fixed (byte* buffer = bufferLock.Buffer)
			{
				*(ulong*)buffer = value;
			}
			stream.Write(bufferLock.Buffer, 0, 8);
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public unsafe static void Write(this Stream stream, int value)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			fixed (byte* buffer = bufferLock.Buffer)
			{
				*(int*)buffer = value;
			}
			stream.Write(bufferLock.Buffer, 0, 4);
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public unsafe static void Write(this Stream stream, uint value)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			fixed (byte* buffer = bufferLock.Buffer)
			{
				*(uint*)buffer = value;
			}
			stream.Write(bufferLock.Buffer, 0, 4);
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public unsafe static void Write(this Stream stream, short value)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			fixed (byte* buffer = bufferLock.Buffer)
			{
				*(short*)buffer = value;
			}
			stream.Write(bufferLock.Buffer, 0, 2);
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public unsafe static void Write(this Stream stream, ushort value)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			fixed (byte* buffer = bufferLock.Buffer)
			{
				*(ushort*)buffer = value;
			}
			stream.Write(bufferLock.Buffer, 0, 2);
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public static void Write(this Stream stream, byte value)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			bufferLock.Buffer[0] = value;
			stream.Write(bufferLock.Buffer, 0, 1);
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public static void Write(this Stream stream, sbyte value)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			bufferLock.Buffer[0] = (byte)value;
			stream.Write(bufferLock.Buffer, 0, 1);
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public static void Write(this Stream stream, bool value)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			bufferLock.Buffer[0] = (byte)(value ? 1u : 0u);
			stream.Write(bufferLock.Buffer, 0, 1);
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public static bool ReadBoolean(this Stream stream)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			stream.Read(bufferLock.Buffer, 0, 1);
			return bufferLock.Buffer[0] == 1;
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public static sbyte ReadSByte(this Stream stream)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			stream.Read(bufferLock.Buffer, 0, 1);
			return (sbyte)bufferLock.Buffer[0];
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public static byte ReadByte(this Stream stream)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			stream.Read(bufferLock.Buffer, 0, 1);
			return bufferLock.Buffer[0];
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public unsafe static short ReadInt16(this Stream stream)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			stream.Read(bufferLock.Buffer, 0, 2);
			fixed (byte* buffer = bufferLock.Buffer)
			{
				return *(short*)buffer;
			}
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public unsafe static ushort ReadUInt16(this Stream stream)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			stream.Read(bufferLock.Buffer, 0, 2);
			fixed (byte* buffer = bufferLock.Buffer)
			{
				return *(ushort*)buffer;
			}
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public unsafe static int ReadInt32(this Stream stream)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			stream.Read(bufferLock.Buffer, 0, 4);
			fixed (byte* buffer = bufferLock.Buffer)
			{
				return *(int*)buffer;
			}
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public unsafe static uint ReadUInt32(this Stream stream)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			stream.Read(bufferLock.Buffer, 0, 4);
			fixed (byte* buffer = bufferLock.Buffer)
			{
				return *(uint*)buffer;
			}
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public unsafe static long ReadInt64(this Stream stream)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			stream.Read(bufferLock.Buffer, 0, 8);
			fixed (byte* buffer = bufferLock.Buffer)
			{
				return *(long*)buffer;
			}
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public unsafe static ulong ReadUInt64(this Stream stream)
	{
		BufferPool.BufferLock bufferLock = _bufferPool.AcquireBuffer();
		try
		{
			stream.Read(bufferLock.Buffer, 0, 8);
			fixed (byte* buffer = bufferLock.Buffer)
			{
				return *(ulong*)buffer;
			}
		}
		finally
		{
			((IDisposable)bufferLock/*cast due to constrained. prefix*/).Dispose();
		}
	}

	public static TimeSpan ReadTimeSpan(this Stream stream)
	{
		return new TimeSpan(stream.ReadInt64());
	}

	public static DateTime ReadDateTime(this Stream stream)
	{
		return new DateTime(stream.ReadInt64());
	}

	public static decimal ReadDecimal(this Stream stream)
	{
		int[] array = new int[4];
		for (int i = 0; i < array.Length; i++)
		{
			array[i] = stream.ReadInt32();
		}
		return new decimal(array);
	}
}
