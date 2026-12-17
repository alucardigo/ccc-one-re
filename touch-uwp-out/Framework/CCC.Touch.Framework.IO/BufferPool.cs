using System;
using System.Collections.Generic;

namespace CCC.Touch.Framework.IO;

public class BufferPool
{
	public struct BufferLock(BufferPool bufferPool, byte[] buffer) : IDisposable
	{
		private BufferPool _bufferPool = bufferPool;

		public byte[] Buffer = buffer;

		public void Release()
		{
			if (Buffer != null)
			{
				_bufferPool.ReleaseBuffer(Buffer);
				_bufferPool = null;
				Buffer = null;
			}
		}

		public void Dispose()
		{
			Release();
		}
	}

	private static List<BufferPool> _pools = new List<BufferPool>();

	private readonly string _name;

	private readonly int _initialCapacity;

	private readonly int _bufferSize;

	private readonly Queue<byte[]> _freeBuffers;

	private int _misses;

	public static List<BufferPool> Pools
	{
		get
		{
			return _pools;
		}
		set
		{
			_pools = value;
		}
	}

	public BufferPool(string name, int initialCapacity, int bufferSize)
	{
		_name = name;
		_initialCapacity = initialCapacity;
		_bufferSize = bufferSize;
		_freeBuffers = new Queue<byte[]>(initialCapacity);
		for (int i = 0; i < initialCapacity; i++)
		{
			_freeBuffers.Enqueue(new byte[bufferSize]);
		}
		lock (_pools)
		{
			_pools.Add(this);
		}
	}

	public void GetInfo(out string name, out int freeCount, out int initialCapacity, out int currentCapacity, out int bufferSize, out int misses)
	{
		lock (this)
		{
			name = _name;
			freeCount = _freeBuffers.Count;
			initialCapacity = _initialCapacity;
			currentCapacity = _initialCapacity * (1 + _misses);
			bufferSize = _bufferSize;
			misses = _misses;
		}
	}

	public BufferLock AcquireBuffer()
	{
		lock (this)
		{
			if (_freeBuffers.Count > 0)
			{
				return new BufferLock(this, _freeBuffers.Dequeue());
			}
			_misses++;
			for (int i = 0; i < _initialCapacity; i++)
			{
				_freeBuffers.Enqueue(new byte[_bufferSize]);
			}
			return new BufferLock(this, _freeBuffers.Dequeue());
		}
	}

	private void ReleaseBuffer(byte[] buffer)
	{
		if (buffer == null)
		{
			return;
		}
		lock (this)
		{
			_freeBuffers.Enqueue(buffer);
		}
	}

	public void Free()
	{
		lock (_pools)
		{
			_pools.Remove(this);
		}
	}
}
