using System.IO;
using System.IO.Compression;
using System.Threading.Tasks;

namespace CCC.Touch.Framework.Compression;

internal sealed class GZipCompressor : ICompressor
{
	private const int READ_BLOCK_SIZE = 4096;

	public Task<byte[]> CompressAsync(byte[] uncompressedData)
	{
		return Task.Run(() =>
		{
			using MemoryStream memoryStream = new MemoryStream();
			using (GZipStream gZipStream = new GZipStream(memoryStream, CompressionMode.Compress, leaveOpen: true))
			{
				gZipStream.Write(uncompressedData, 0, uncompressedData.Length);
			}
			return memoryStream.ToArray();
		});
	}

	public Task<byte[]> DecompressAsync(byte[] compressedData)
	{
		MemoryStream compressedMemoryStream = new MemoryStream(compressedData);
		Task<byte[]> task = DecompressAsync(compressedMemoryStream);
		task.ContinueWith((Task<byte[]> t) =>
		{
			compressedMemoryStream.Dispose();
		});
		return task;
	}

	public Task<byte[]> DecompressAsync(MemoryStream compressedMemoryStream)
	{
		return Task.Run(() =>
		{
			using MemoryStream memoryStream = new MemoryStream();
			using GZipStream gZipStream = new GZipStream(compressedMemoryStream, CompressionMode.Decompress, leaveOpen: true);
			byte[] buffer = new byte[4096];
			while (true)
			{
				int num = gZipStream.Read(buffer, 0, 4096);
				if (num <= 0)
				{
					break;
				}
				memoryStream.Write(buffer, 0, num);
			}
			return memoryStream.ToArray();
		});
	}
}
